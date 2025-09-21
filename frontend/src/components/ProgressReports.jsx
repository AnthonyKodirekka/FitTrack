import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { 
  BarChart, 
  Bar, 
  XAxis, 
  YAxis, 
  CartesianGrid, 
  Tooltip, 
  ResponsiveContainer,
  LineChart,
  Line,
  PieChart,
  Pie,
  Cell
} from 'recharts';
import { Calendar, TrendingUp, Target, Award } from 'lucide-react';

const ProgressReports = () => {
  const [timeRange, setTimeRange] = useState('week');
  const [workoutData, setWorkoutData] = useState([]);
  const [mealData, setMealData] = useState([]);
  const [stats, setStats] = useState({
    totalWorkouts: 0,
    totalCaloriesBurned: 0,
    totalCaloriesConsumed: 0,
    averageWorkoutDuration: 0,
    macroDistribution: []
  });
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchProgressData();
  }, [timeRange]);

  const fetchProgressData = async () => {
    setLoading(true);
    try {
      const { startDate, endDate } = getDateRange(timeRange);
      
      const [workoutsRes, mealsRes, caloriesBurnedRes, caloriesConsumedRes, macrosRes] = await Promise.all([
        axios.get(`/api/workouts/range?startDate=${startDate}&endDate=${endDate}`),
        axios.get(`/api/meals/range?startDate=${startDate}&endDate=${endDate}`),
        axios.get(`/api/workouts/stats/calories?startDate=${startDate}&endDate=${endDate}`),
        axios.get(`/api/meals/stats/calories?startDate=${startDate}&endDate=${endDate}`),
        axios.get(`/api/meals/stats/macros?startDate=${startDate}&endDate=${endDate}`)
      ]);

      setWorkoutData(processWorkoutData(workoutsRes.data));
      setMealData(processMealData(mealsRes.data));
      
      setStats({
        totalWorkouts: workoutsRes.data.length,
        totalCaloriesBurned: caloriesBurnedRes.data.totalCaloriesBurned || 0,
        totalCaloriesConsumed: caloriesConsumedRes.data.totalCaloriesConsumed || 0,
        averageWorkoutDuration: calculateAverageDuration(workoutsRes.data),
        macroDistribution: [
          { name: 'Protein', value: macrosRes.data.totalProtein || 0, color: '#3b82f6' },
          { name: 'Carbs', value: macrosRes.data.totalCarbohydrates || 0, color: '#10b981' },
          { name: 'Fats', value: macrosRes.data.totalFats || 0, color: '#f59e0b' }
        ]
      });
    } catch (error) {
      console.error('Error fetching progress data:', error);
    } finally {
      setLoading(false);
    }
  };

  const getDateRange = (range) => {
    const now = new Date();
    let startDate, endDate;

    switch (range) {
      case 'week':
        startDate = new Date(now.setDate(now.getDate() - now.getDay()));
        endDate = new Date(now.setDate(now.getDate() - now.getDay() + 6));
        break;
      case 'month':
        startDate = new Date(now.getFullYear(), now.getMonth(), 1);
        endDate = new Date(now.getFullYear(), now.getMonth() + 1, 0);
        break;
      case 'year':
        startDate = new Date(now.getFullYear(), 0, 1);
        endDate = new Date(now.getFullYear(), 11, 31);
        break;
      default:
        startDate = new Date(now.setDate(now.getDate() - 7));
        endDate = new Date();
    }

    return {
      startDate: startDate.toISOString(),
      endDate: endDate.toISOString()
    };
  };

  const processWorkoutData = (workouts) => {
    const dailyData = {};
    
    workouts.forEach(workout => {
      const date = new Date(workout.scheduledDate).toLocaleDateString();
      if (!dailyData[date]) {
        dailyData[date] = { date, workouts: 0, calories: 0, duration: 0 };
      }
      dailyData[date].workouts += 1;
      dailyData[date].calories += workout.caloriesBurned || 0;
      dailyData[date].duration += workout.duration || 0;
    });

    return Object.values(dailyData).sort((a, b) => new Date(a.date) - new Date(b.date));
  };

  const processMealData = (meals) => {
    const dailyData = {};
    
    meals.forEach(meal => {
      const date = new Date(meal.consumedAt).toLocaleDateString();
      if (!dailyData[date]) {
        dailyData[date] = { date, calories: 0, protein: 0, carbs: 0, fats: 0 };
      }
      dailyData[date].calories += meal.totalCalories || 0;
      dailyData[date].protein += meal.protein || 0;
      dailyData[date].carbs += meal.carbohydrates || 0;
      dailyData[date].fats += meal.fats || 0;
    });

    return Object.values(dailyData).sort((a, b) => new Date(a.date) - new Date(b.date));
  };

  const calculateAverageDuration = (workouts) => {
    if (workouts.length === 0) return 0;
    const totalDuration = workouts.reduce((sum, workout) => sum + (workout.duration || 0), 0);
    return Math.round(totalDuration / workouts.length);
  };

  const getCalorieBalance = () => {
    return stats.totalCaloriesBurned - stats.totalCaloriesConsumed;
  };

  if (loading) {
    return <div className="loading">Loading progress data...</div>;
  }

  return (
    <div className="space-y-6">
      <div className="flex justify-between items-center">
        <h1 className="text-3xl font-bold text-gray-900">Progress Reports</h1>
        <div className="flex space-x-2">
          <select
            value={timeRange}
            onChange={(e) => setTimeRange(e.target.value)}
            className="form-select"
          >
            <option value="week">This Week</option>
            <option value="month">This Month</option>
            <option value="year">This Year</option>
          </select>
        </div>
      </div>

      {/* Stats Overview */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        <div className="card">
          <div className="flex items-center">
            <div className="p-3 bg-blue-100 rounded-lg">
              <Target className="h-6 w-6 text-blue-600" />
            </div>
            <div className="ml-4">
              <p className="text-sm font-medium text-gray-600">Total Workouts</p>
              <p className="text-2xl font-bold text-gray-900">{stats.totalWorkouts}</p>
            </div>
          </div>
        </div>

        <div className="card">
          <div className="flex items-center">
            <div className="p-3 bg-red-100 rounded-lg">
              <TrendingUp className="h-6 w-6 text-red-600" />
            </div>
            <div className="ml-4">
              <p className="text-sm font-medium text-gray-600">Calories Burned</p>
              <p className="text-2xl font-bold text-gray-900">{stats.totalCaloriesBurned}</p>
            </div>
          </div>
        </div>

        <div className="card">
          <div className="flex items-center">
            <div className="p-3 bg-green-100 rounded-lg">
              <Award className="h-6 w-6 text-green-600" />
            </div>
            <div className="ml-4">
              <p className="text-sm font-medium text-gray-600">Calories Consumed</p>
              <p className="text-2xl font-bold text-gray-900">{stats.totalCaloriesConsumed}</p>
            </div>
          </div>
        </div>

        <div className="card">
          <div className="flex items-center">
            <div className="p-3 bg-yellow-100 rounded-lg">
              <Calendar className="h-6 w-6 text-yellow-600" />
            </div>
            <div className="ml-4">
              <p className="text-sm font-medium text-gray-600">Avg Duration</p>
              <p className="text-2xl font-bold text-gray-900">{stats.averageWorkoutDuration} min</p>
            </div>
          </div>
        </div>
      </div>

      {/* Calorie Balance */}
      <div className="card">
        <h3 className="text-lg font-semibold text-gray-900 mb-4">Calorie Balance</h3>
        <div className="text-center">
          <div className={`text-4xl font-bold ${getCalorieBalance() >= 0 ? 'text-green-600' : 'text-red-600'}`}>
            {getCalorieBalance() >= 0 ? '+' : ''}{getCalorieBalance()}
          </div>
          <p className="text-gray-600 mt-2">
            {getCalorieBalance() >= 0 ? 'Calorie deficit' : 'Calorie surplus'}
          </p>
        </div>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        {/* Workout Progress */}
        <div className="card">
          <h3 className="text-lg font-semibold text-gray-900 mb-4">Workout Progress</h3>
          <ResponsiveContainer width="100%" height={300}>
            <BarChart data={workoutData}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="date" />
              <YAxis />
              <Tooltip />
              <Bar dataKey="workouts" fill="#3b82f6" />
            </BarChart>
          </ResponsiveContainer>
        </div>

        {/* Nutrition Progress */}
        <div className="card">
          <h3 className="text-lg font-semibold text-gray-900 mb-4">Nutrition Progress</h3>
          <ResponsiveContainer width="100%" height={300}>
            <LineChart data={mealData}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="date" />
              <YAxis />
              <Tooltip />
              <Line type="monotone" dataKey="calories" stroke="#10b981" strokeWidth={2} />
            </LineChart>
          </ResponsiveContainer>
        </div>
      </div>

      {/* Macro Distribution */}
      <div className="card">
        <h3 className="text-lg font-semibold text-gray-900 mb-4">Macro Distribution</h3>
        <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
          <div className="h-64">
            <ResponsiveContainer width="100%" height="100%">
              <PieChart>
                <Pie
                  data={stats.macroDistribution}
                  cx="50%"
                  cy="50%"
                  innerRadius={60}
                  outerRadius={100}
                  paddingAngle={5}
                  dataKey="value"
                >
                  {stats.macroDistribution.map((entry, index) => (
                    <Cell key={`cell-${index}`} fill={entry.color} />
                  ))}
                </Pie>
                <Tooltip />
              </PieChart>
            </ResponsiveContainer>
          </div>
          <div className="space-y-4">
            {stats.macroDistribution.map((macro, index) => (
              <div key={macro.name} className="flex items-center justify-between">
                <div className="flex items-center">
                  <div 
                    className="w-4 h-4 rounded-full mr-3" 
                    style={{ backgroundColor: macro.color }}
                  ></div>
                  <span className="font-medium text-gray-900">{macro.name}</span>
                </div>
                <span className="text-lg font-bold text-gray-900">{macro.value}g</span>
              </div>
            ))}
          </div>
        </div>
      </div>

      {/* Detailed Charts */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        {/* Workout Duration */}
        <div className="card">
          <h3 className="text-lg font-semibold text-gray-900 mb-4">Workout Duration</h3>
          <ResponsiveContainer width="100%" height={300}>
            <BarChart data={workoutData}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="date" />
              <YAxis />
              <Tooltip />
              <Bar dataKey="duration" fill="#8b5cf6" />
            </BarChart>
          </ResponsiveContainer>
        </div>

        {/* Calories Burned */}
        <div className="card">
          <h3 className="text-lg font-semibold text-gray-900 mb-4">Calories Burned</h3>
          <ResponsiveContainer width="100%" height={300}>
            <BarChart data={workoutData}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="date" />
              <YAxis />
              <Tooltip />
              <Bar dataKey="calories" fill="#ef4444" />
            </BarChart>
          </ResponsiveContainer>
        </div>
      </div>
    </div>
  );
};

export default ProgressReports;

