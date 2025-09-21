import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { Plus, Calendar, Clock, Flame, CheckCircle, XCircle } from 'lucide-react';

const WorkoutPlanner = () => {
  const [workouts, setWorkouts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showForm, setShowForm] = useState(false);
  const [editingWorkout, setEditingWorkout] = useState(null);
  const [formData, setFormData] = useState({
    name: '',
    description: '',
    type: '',
    duration: '',
    caloriesBurned: '',
    difficulty: '',
    scheduledDate: '',
    status: 'scheduled'
  });

  useEffect(() => {
    fetchWorkouts();
  }, []);

  const fetchWorkouts = async () => {
    try {
      const response = await axios.get('/api/workouts');
      setWorkouts(response.data);
    } catch (error) {
      console.error('Error fetching workouts:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (editingWorkout) {
        await axios.put(`/api/workouts/${editingWorkout.id}`, formData);
      } else {
        await axios.post('/api/workouts', formData);
      }
      fetchWorkouts();
      resetForm();
    } catch (error) {
      console.error('Error saving workout:', error);
    }
  };

  const resetForm = () => {
    setFormData({
      name: '',
      description: '',
      type: '',
      duration: '',
      caloriesBurned: '',
      difficulty: '',
      scheduledDate: '',
      status: 'scheduled'
    });
    setShowForm(false);
    setEditingWorkout(null);
  };

  const handleEdit = (workout) => {
    setEditingWorkout(workout);
    setFormData({
      name: workout.name,
      description: workout.description || '',
      type: workout.type,
      duration: workout.duration.toString(),
      caloriesBurned: workout.caloriesBurned.toString(),
      difficulty: workout.difficulty,
      scheduledDate: workout.scheduledDate ? new Date(workout.scheduledDate).toISOString().slice(0, 16) : '',
      status: workout.status
    });
    setShowForm(true);
  };

  const handleDelete = async (workoutId) => {
    if (window.confirm('Are you sure you want to delete this workout?')) {
      try {
        await axios.delete(`/api/workouts/${workoutId}`);
        fetchWorkouts();
      } catch (error) {
        console.error('Error deleting workout:', error);
      }
    }
  };

  const handleComplete = async (workoutId) => {
    try {
      await axios.post(`/api/workouts/${workoutId}/complete`);
      fetchWorkouts();
    } catch (error) {
      console.error('Error completing workout:', error);
    }
  };

  const getStatusIcon = (status) => {
    switch (status) {
      case 'completed':
        return <CheckCircle className="h-5 w-5 text-green-600" />;
      case 'scheduled':
        return <Clock className="h-5 w-5 text-yellow-600" />;
      case 'skipped':
        return <XCircle className="h-5 w-5 text-red-600" />;
      default:
        return <Clock className="h-5 w-5 text-gray-600" />;
    }
  };

  const getStatusColor = (status) => {
    switch (status) {
      case 'completed':
        return 'bg-green-100 text-green-800';
      case 'scheduled':
        return 'bg-yellow-100 text-yellow-800';
      case 'skipped':
        return 'bg-red-100 text-red-800';
      default:
        return 'bg-gray-100 text-gray-800';
    }
  };

  if (loading) {
    return <div className="loading">Loading workouts...</div>;
  }

  return (
    <div className="space-y-6">
      <div className="flex justify-between items-center">
        <h1 className="text-3xl font-bold text-gray-900">Workout Planner</h1>
        <button
          onClick={() => setShowForm(true)}
          className="btn btn-primary"
        >
          <Plus className="h-4 w-4 mr-2" />
          Add Workout
        </button>
      </div>

      {/* Workout Form */}
      {showForm && (
        <div className="card">
          <h2 className="text-xl font-semibold text-gray-900 mb-4">
            {editingWorkout ? 'Edit Workout' : 'Add New Workout'}
          </h2>
          <form onSubmit={handleSubmit} className="space-y-4">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label htmlFor="name" className="form-label">Workout Name *</label>
                <input
                  type="text"
                  id="name"
                  name="name"
                  required
                  className="form-input"
                  value={formData.name}
                  onChange={handleChange}
                />
              </div>
              <div>
                <label htmlFor="type" className="form-label">Type *</label>
                <select
                  id="type"
                  name="type"
                  required
                  className="form-select"
                  value={formData.type}
                  onChange={handleChange}
                >
                  <option value="">Select type</option>
                  <option value="cardio">Cardio</option>
                  <option value="strength">Strength</option>
                  <option value="flexibility">Flexibility</option>
                  <option value="sports">Sports</option>
                </select>
              </div>
            </div>

            <div>
              <label htmlFor="description" className="form-label">Description</label>
              <textarea
                id="description"
                name="description"
                rows="3"
                className="form-input"
                value={formData.description}
                onChange={handleChange}
              />
            </div>

            <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
              <div>
                <label htmlFor="duration" className="form-label">Duration (minutes) *</label>
                <input
                  type="number"
                  id="duration"
                  name="duration"
                  required
                  className="form-input"
                  value={formData.duration}
                  onChange={handleChange}
                />
              </div>
              <div>
                <label htmlFor="caloriesBurned" className="form-label">Calories Burned *</label>
                <input
                  type="number"
                  id="caloriesBurned"
                  name="caloriesBurned"
                  required
                  className="form-input"
                  value={formData.caloriesBurned}
                  onChange={handleChange}
                />
              </div>
              <div>
                <label htmlFor="difficulty" className="form-label">Difficulty *</label>
                <select
                  id="difficulty"
                  name="difficulty"
                  required
                  className="form-select"
                  value={formData.difficulty}
                  onChange={handleChange}
                >
                  <option value="">Select difficulty</option>
                  <option value="beginner">Beginner</option>
                  <option value="intermediate">Intermediate</option>
                  <option value="advanced">Advanced</option>
                </select>
              </div>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label htmlFor="scheduledDate" className="form-label">Scheduled Date *</label>
                <input
                  type="datetime-local"
                  id="scheduledDate"
                  name="scheduledDate"
                  required
                  className="form-input"
                  value={formData.scheduledDate}
                  onChange={handleChange}
                />
              </div>
              <div>
                <label htmlFor="status" className="form-label">Status *</label>
                <select
                  id="status"
                  name="status"
                  required
                  className="form-select"
                  value={formData.status}
                  onChange={handleChange}
                >
                  <option value="scheduled">Scheduled</option>
                  <option value="completed">Completed</option>
                  <option value="skipped">Skipped</option>
                </select>
              </div>
            </div>

            <div className="flex space-x-4">
              <button type="submit" className="btn btn-primary">
                {editingWorkout ? 'Update Workout' : 'Add Workout'}
              </button>
              <button type="button" onClick={resetForm} className="btn btn-secondary">
                Cancel
              </button>
            </div>
          </form>
        </div>
      )}

      {/* Workouts List */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {workouts.map((workout) => (
          <div key={workout.id} className="card">
            <div className="flex items-start justify-between mb-4">
              <div className="flex items-center">
                {getStatusIcon(workout.status)}
                <span className={`ml-2 px-2 py-1 text-xs rounded-full ${getStatusColor(workout.status)}`}>
                  {workout.status}
                </span>
              </div>
              <div className="flex space-x-2">
                <button
                  onClick={() => handleEdit(workout)}
                  className="text-blue-600 hover:text-blue-500"
                >
                  Edit
                </button>
                <button
                  onClick={() => handleDelete(workout.id)}
                  className="text-red-600 hover:text-red-500"
                >
                  Delete
                </button>
              </div>
            </div>

            <h3 className="text-lg font-semibold text-gray-900 mb-2">{workout.name}</h3>
            <p className="text-sm text-gray-600 mb-4">{workout.description}</p>

            <div className="space-y-2 mb-4">
              <div className="flex items-center text-sm text-gray-600">
                <Calendar className="h-4 w-4 mr-2" />
                {new Date(workout.scheduledDate).toLocaleDateString()}
              </div>
              <div className="flex items-center text-sm text-gray-600">
                <Clock className="h-4 w-4 mr-2" />
                {workout.duration} minutes
              </div>
              <div className="flex items-center text-sm text-gray-600">
                <Flame className="h-4 w-4 mr-2" />
                {workout.caloriesBurned} calories
              </div>
            </div>

            <div className="flex items-center justify-between">
              <span className="text-sm font-medium text-gray-700 capitalize">
                {workout.type} • {workout.difficulty}
              </span>
              {workout.status === 'scheduled' && (
                <button
                  onClick={() => handleComplete(workout.id)}
                  className="btn btn-success text-sm"
                >
                  Complete
                </button>
              )}
            </div>
          </div>
        ))}
      </div>

      {workouts.length === 0 && (
        <div className="text-center py-12">
          <Dumbbell className="h-12 w-12 text-gray-400 mx-auto mb-4" />
          <h3 className="text-lg font-medium text-gray-900 mb-2">No workouts yet</h3>
          <p className="text-gray-600 mb-4">Start by adding your first workout!</p>
          <button
            onClick={() => setShowForm(true)}
            className="btn btn-primary"
          >
            <Plus className="h-4 w-4 mr-2" />
            Add Workout
          </button>
        </div>
      )}
    </div>
  );
};

export default WorkoutPlanner;

