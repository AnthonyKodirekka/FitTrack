import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import axios from 'axios';
import { 
  Dumbbell, 
  Utensils, 
  TrendingUp, 
  Target,
  Calendar,
  Flame,
  Apple
} from 'lucide-react';
import { LineChart, Line, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer, PieChart, Pie, Cell } from 'recharts';

const Dashboard = () => {
  const [stats, setStats] = useState({
    totalWorkouts: 0,
    totalMeals: 0,
    caloriesBurned: 0,
    caloriesConsumed: 0,
    activeRecommendations: 0
  });
  const [recentWorkouts, setRecentWorkouts] = useState([]);
  const [recentMeals, setRecentMeals] = useState([]);
  const [recommendations, setRecommendations] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchDashboardData();
  }, []);

  const fetchDashboardData = async () => {
    try {
      const today = new Date();
      const startOfWeek = new Date(today.setDate(today.getDate() - today.getDay()));
      const endOfWeek = new Date(today.setDate(today.getDate() - today.getDay() + 6));

      const [workoutsRes, mealsRes, recommendationsRes, caloriesBurnedRes, caloriesConsumedRes] = await Promise.all([
        axios.get('/api/workouts'),
        axios.get('/api/meals'),
        axios.get('/api/recommendations/active'),
        axios.get(`/api/workouts/stats/calories?startDate=${startOfWeek.toISOString()}&endDate=${endOfWeek.toISOString()}`),
        axios.get(`/api/meals/stats/calories?startDate=${startOfWeek.toISOString()}&endDate=${endOfWeek.toISOString()}`)
      ]);

      setRecentWorkouts(workoutsRes.data.slice(0, 3));
      setRecentMeals(mealsRes.data.slice(0, 3));
      setRecommendations(recommendationsRes.data.slice(0, 3));
      
      setStats({
        totalWorkouts: workoutsRes.data.length,
        totalMeals: mealsRes.data.length,
        caloriesBurned: caloriesBurnedRes.data.totalCaloriesBurned || 0,
        caloriesConsumed: caloriesConsumedRes.data.totalCaloriesConsumed || 0,
        activeRecommendations: recommendationsRes.data.length
      });
    } catch (error) {
      console.error('Error fetching dashboard data:', error);
    } finally {
      setLoading(false);
    }
  };

  const generateRecommendations = async () => {
    try {
      await axios.post('/api/recommendations/generate');
      fetchDashboardData();
    } catch (error) {
      console.error('Error generating recommendations:', error);
    }
  };

  const workoutData = [
    { name: 'Mon', workouts: 1 },
    { name: 'Tue', workouts: 2 },
    { name: 'Wed', workouts: 0 },
    { name: 'Thu', workouts: 1 },
    { name: 'Fri', workouts: 3 },
    { name: 'Sat', workouts: 2 },
    { name: 'Sun', workouts: 1 }
  ];

  const macroData = [
    { name: 'Protein', value: 30, color: '#3b82f6' },
    { name: 'Carbs', value: 45, color: '#10b981' },
    { name: 'Fats', value: 25, color: '#f59e0b' }
  ];

  if (loading) {
    return <div className="loading">Loading dashboard...</div>;
  }

  return (
    <div className="space-y-6">
      <div className="flex justify-between items-center">
        <h1 className="text-3xl font-bold text-gray-900">Dashboard</h1>
        <button
          onClick={generateRecommendations}
          className="btn btn-primary"
        >
          Generate Recommendations
        </button>
      </div>

      {/* Stats Cards */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        <div className="card">
          <div className="flex items-center">
            <div className="p-3 bg-blue-100 rounded-lg">
              <Dumbbell className="h-6 w-6 text-blue-600" />
            </div>
            <div className="ml-4">
              <p className="text-sm font-medium text-gray-600">Total Workouts</p>
              <p className="text-2xl font-bold text-gray-900">{stats.totalWorkouts}</p>
            </div>
          </div>
        </div>

        <div className="card">
          <div className="flex items-center">
            <div className="p-3 bg-green-100 rounded-lg">
              <Utensils className="h-6 w-6 text-green-600" />
            </div>
            <div className="ml-4">
              <p className="text-sm font-medium text-gray-600">Total Meals</p>
              <p className="text-2xl font-bold text-gray-900">{stats.totalMeals}</p>
            </div>
          </div>
        </div>

        <div className="card">
          <div className="flex items-center">
            <div className="p-3 bg-red-100 rounded-lg">
              <Flame className="h-6 w-6 text-red-600" />
            </div>
            <div className="ml-4">
              <p className="text-sm font-medium text-gray-600">Calories Burned</p>
              <p className="text-2xl font-bold text-gray-900">{stats.caloriesBurned}</p>
            </div>
          </div>
        </div>

        <div className="card">
          <div className="flex items-center">
            <div className="p-3 bg-yellow-100 rounded-lg">
              <Apple className="h-6 w-6 text-yellow-600" />
            </div>
            <div className="ml-4">
              <p className="text-sm font-medium text-gray-600">Calories Consumed</p>
              <p className="text-2xl font-bold text-gray-900">{stats.caloriesConsumed}</p>
            </div>
          </div>
        </div>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        {/* Workout Progress Chart */}
        <div className="card">
          <h3 className="text-lg font-semibold text-gray-900 mb-4">Weekly Workout Progress</h3>
          <ResponsiveContainer width="100%" height={300}>
            <LineChart data={workoutData}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="name" />
              <YAxis />
              <Tooltip />
              <Line type="monotone" dataKey="workouts" stroke="#3b82f6" strokeWidth={2} />
            </LineChart>
          </ResponsiveContainer>
        </div>

        {/* Macro Distribution */}
        <div className="card">
          <h3 className="text-lg font-semibold text-gray-900 mb-4">Macro Distribution</h3>
          <ResponsiveContainer width="100%" height={300}>
            <PieChart>
              <Pie
                data={macroData}
                cx="50%"
                cy="50%"
                innerRadius={60}
                outerRadius={100}
                paddingAngle={5}
                dataKey="value"
              >
                {macroData.map((entry, index) => (
                  <Cell key={`cell-${index}`} fill={entry.color} />
                ))}
              </Pie>
              <Tooltip />
            </PieChart>
          </ResponsiveContainer>
        </div>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        {/* Recent Workouts */}
        <div className="card">
          <div className="flex items-center justify-between mb-4">
            <h3 className="text-lg font-semibold text-gray-900">Recent Workouts</h3>
            <Link to="/workouts" className="text-blue-600 hover:text-blue-500 text-sm">
              View all
            </Link>
          </div>
          <div className="space-y-3">
            {recentWorkouts.length > 0 ? (
              recentWorkouts.map((workout) => (
                <div key={workout.id} className="flex items-center justify-between p-3 bg-gray-50 rounded-lg">
                  <div>
                    <p className="font-medium text-gray-900">{workout.name}</p>
                    <p className="text-sm text-gray-500">{workout.type} • {workout.duration} min</p>
                  </div>
                  <span className={`px-2 py-1 text-xs rounded-full ${
                    workout.status === 'completed' 
                      ? 'bg-green-100 text-green-800' 
                      : 'bg-yellow-100 text-yellow-800'
                  }`}>
                    {workout.status}
                  </span>
                </div>
              ))
            ) : (
              <p className="text-gray-500 text-center py-4">No recent workouts</p>
            )}
          </div>
        </div>

        {/* Recent Meals */}
        <div className="card">
          <div className="flex items-center justify-between mb-4">
            <h3 className="text-lg font-semibold text-gray-900">Recent Meals</h3>
            <Link to="/meals" className="text-blue-600 hover:text-blue-500 text-sm">
              View all
            </Link>
          </div>
          <div className="space-y-3">
            {recentMeals.length > 0 ? (
              recentMeals.map((meal) => (
                <div key={meal.id} className="flex items-center justify-between p-3 bg-gray-50 rounded-lg">
                  <div>
                    <p className="font-medium text-gray-900">{meal.name}</p>
                    <p className="text-sm text-gray-500">{meal.mealType} • {meal.totalCalories} cal</p>
                  </div>
                  <span className="text-sm text-gray-500">
                    {new Date(meal.consumedAt).toLocaleDateString()}
                  </span>
                </div>
              ))
            ) : (
              <p className="text-gray-500 text-center py-4">No recent meals</p>
            )}
          </div>
        </div>

        {/* Recommendations */}
        <div className="card">
          <div className="flex items-center justify-between mb-4">
            <h3 className="text-lg font-semibold text-gray-900">Recommendations</h3>
            <Link to="/progress" className="text-blue-600 hover:text-blue-500 text-sm">
              View all
            </Link>
          </div>
          <div className="space-y-3">
            {recommendations.length > 0 ? (
              recommendations.map((rec) => (
                <div key={rec.id} className="p-3 bg-blue-50 rounded-lg">
                  <p className="font-medium text-blue-900">{rec.title}</p>
                  <p className="text-sm text-blue-700 mt-1">{rec.description}</p>
                  <span className={`inline-block mt-2 px-2 py-1 text-xs rounded-full ${
                    rec.priority === 'high' 
                      ? 'bg-red-100 text-red-800' 
                      : rec.priority === 'medium'
                      ? 'bg-yellow-100 text-yellow-800'
                      : 'bg-green-100 text-green-800'
                  }`}>
                    {rec.priority} priority
                  </span>
                </div>
              ))
            ) : (
              <p className="text-gray-500 text-center py-4">No active recommendations</p>
            )}
          </div>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;

