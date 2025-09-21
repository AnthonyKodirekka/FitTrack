import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { Plus, Utensils, Clock, Apple, Trash2, Edit } from 'lucide-react';

const MealTracker = () => {
  const [meals, setMeals] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showForm, setShowForm] = useState(false);
  const [editingMeal, setEditingMeal] = useState(null);
  const [formData, setFormData] = useState({
    name: '',
    description: '',
    mealType: '',
    consumedAt: '',
    totalCalories: '',
    protein: '',
    carbohydrates: '',
    fats: '',
    fiber: '',
    sugar: ''
  });

  useEffect(() => {
    fetchMeals();
  }, []);

  const fetchMeals = async () => {
    try {
      const response = await axios.get('/api/meals');
      setMeals(response.data);
    } catch (error) {
      console.error('Error fetching meals:', error);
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
      const mealData = {
        ...formData,
        totalCalories: parseInt(formData.totalCalories),
        protein: parseFloat(formData.protein),
        carbohydrates: parseFloat(formData.carbohydrates),
        fats: parseFloat(formData.fats),
        fiber: parseFloat(formData.fiber),
        sugar: parseFloat(formData.sugar),
        consumedAt: new Date(formData.consumedAt).toISOString()
      };

      if (editingMeal) {
        await axios.put(`/api/meals/${editingMeal.id}`, mealData);
      } else {
        await axios.post('/api/meals', mealData);
      }
      fetchMeals();
      resetForm();
    } catch (error) {
      console.error('Error saving meal:', error);
    }
  };

  const resetForm = () => {
    setFormData({
      name: '',
      description: '',
      mealType: '',
      consumedAt: '',
      totalCalories: '',
      protein: '',
      carbohydrates: '',
      fats: '',
      fiber: '',
      sugar: ''
    });
    setShowForm(false);
    setEditingMeal(null);
  };

  const handleEdit = (meal) => {
    setEditingMeal(meal);
    setFormData({
      name: meal.name,
      description: meal.description || '',
      mealType: meal.mealType,
      consumedAt: meal.consumedAt ? new Date(meal.consumedAt).toISOString().slice(0, 16) : '',
      totalCalories: meal.totalCalories.toString(),
      protein: meal.protein.toString(),
      carbohydrates: meal.carbohydrates.toString(),
      fats: meal.fats.toString(),
      fiber: meal.fiber.toString(),
      sugar: meal.sugar.toString()
    });
    setShowForm(true);
  };

  const handleDelete = async (mealId) => {
    if (window.confirm('Are you sure you want to delete this meal?')) {
      try {
        await axios.delete(`/api/meals/${mealId}`);
        fetchMeals();
      } catch (error) {
        console.error('Error deleting meal:', error);
      }
    }
  };

  const getMealTypeIcon = (mealType) => {
    switch (mealType) {
      case 'breakfast':
        return '🌅';
      case 'lunch':
        return '☀️';
      case 'dinner':
        return '🌙';
      case 'snack':
        return '🍎';
      default:
        return '🍽️';
    }
  };

  const getMealTypeColor = (mealType) => {
    switch (mealType) {
      case 'breakfast':
        return 'bg-yellow-100 text-yellow-800';
      case 'lunch':
        return 'bg-orange-100 text-orange-800';
      case 'dinner':
        return 'bg-purple-100 text-purple-800';
      case 'snack':
        return 'bg-green-100 text-green-800';
      default:
        return 'bg-gray-100 text-gray-800';
    }
  };

  if (loading) {
    return <div className="loading">Loading meals...</div>;
  }

  return (
    <div className="space-y-6">
      <div className="flex justify-between items-center">
        <h1 className="text-3xl font-bold text-gray-900">Meal Tracker</h1>
        <button
          onClick={() => setShowForm(true)}
          className="btn btn-primary"
        >
          <Plus className="h-4 w-4 mr-2" />
          Add Meal
        </button>
      </div>

      {/* Meal Form */}
      {showForm && (
        <div className="card">
          <h2 className="text-xl font-semibold text-gray-900 mb-4">
            {editingMeal ? 'Edit Meal' : 'Add New Meal'}
          </h2>
          <form onSubmit={handleSubmit} className="space-y-4">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label htmlFor="name" className="form-label">Meal Name *</label>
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
                <label htmlFor="mealType" className="form-label">Meal Type *</label>
                <select
                  id="mealType"
                  name="mealType"
                  required
                  className="form-select"
                  value={formData.mealType}
                  onChange={handleChange}
                >
                  <option value="">Select meal type</option>
                  <option value="breakfast">Breakfast</option>
                  <option value="lunch">Lunch</option>
                  <option value="dinner">Dinner</option>
                  <option value="snack">Snack</option>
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

            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label htmlFor="consumedAt" className="form-label">Consumed At *</label>
                <input
                  type="datetime-local"
                  id="consumedAt"
                  name="consumedAt"
                  required
                  className="form-input"
                  value={formData.consumedAt}
                  onChange={handleChange}
                />
              </div>
              <div>
                <label htmlFor="totalCalories" className="form-label">Total Calories *</label>
                <input
                  type="number"
                  id="totalCalories"
                  name="totalCalories"
                  required
                  className="form-input"
                  value={formData.totalCalories}
                  onChange={handleChange}
                />
              </div>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
              <div>
                <label htmlFor="protein" className="form-label">Protein (g) *</label>
                <input
                  type="number"
                  step="0.1"
                  id="protein"
                  name="protein"
                  required
                  className="form-input"
                  value={formData.protein}
                  onChange={handleChange}
                />
              </div>
              <div>
                <label htmlFor="carbohydrates" className="form-label">Carbohydrates (g) *</label>
                <input
                  type="number"
                  step="0.1"
                  id="carbohydrates"
                  name="carbohydrates"
                  required
                  className="form-input"
                  value={formData.carbohydrates}
                  onChange={handleChange}
                />
              </div>
              <div>
                <label htmlFor="fats" className="form-label">Fats (g) *</label>
                <input
                  type="number"
                  step="0.1"
                  id="fats"
                  name="fats"
                  required
                  className="form-input"
                  value={formData.fats}
                  onChange={handleChange}
                />
              </div>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label htmlFor="fiber" className="form-label">Fiber (g) *</label>
                <input
                  type="number"
                  step="0.1"
                  id="fiber"
                  name="fiber"
                  required
                  className="form-input"
                  value={formData.fiber}
                  onChange={handleChange}
                />
              </div>
              <div>
                <label htmlFor="sugar" className="form-label">Sugar (g) *</label>
                <input
                  type="number"
                  step="0.1"
                  id="sugar"
                  name="sugar"
                  required
                  className="form-input"
                  value={formData.sugar}
                  onChange={handleChange}
                />
              </div>
            </div>

            <div className="flex space-x-4">
              <button type="submit" className="btn btn-primary">
                {editingMeal ? 'Update Meal' : 'Add Meal'}
              </button>
              <button type="button" onClick={resetForm} className="btn btn-secondary">
                Cancel
              </button>
            </div>
          </form>
        </div>
      )}

      {/* Meals List */}
      <div className="space-y-4">
        {meals.map((meal) => (
          <div key={meal.id} className="card">
            <div className="flex items-start justify-between mb-4">
              <div className="flex items-center">
                <span className="text-2xl mr-3">{getMealTypeIcon(meal.mealType)}</span>
                <div>
                  <h3 className="text-lg font-semibold text-gray-900">{meal.name}</h3>
                  <span className={`inline-block px-2 py-1 text-xs rounded-full ${getMealTypeColor(meal.mealType)}`}>
                    {meal.mealType}
                  </span>
                </div>
              </div>
              <div className="flex space-x-2">
                <button
                  onClick={() => handleEdit(meal)}
                  className="text-blue-600 hover:text-blue-500"
                >
                  <Edit className="h-4 w-4" />
                </button>
                <button
                  onClick={() => handleDelete(meal.id)}
                  className="text-red-600 hover:text-red-500"
                >
                  <Trash2 className="h-4 w-4" />
                </button>
              </div>
            </div>

            {meal.description && (
              <p className="text-sm text-gray-600 mb-4">{meal.description}</p>
            )}

            <div className="grid grid-cols-2 md:grid-cols-4 gap-4 mb-4">
              <div className="text-center">
                <div className="text-2xl font-bold text-blue-600">{meal.totalCalories}</div>
                <div className="text-sm text-gray-500">Calories</div>
              </div>
              <div className="text-center">
                <div className="text-2xl font-bold text-green-600">{meal.protein}g</div>
                <div className="text-sm text-gray-500">Protein</div>
              </div>
              <div className="text-center">
                <div className="text-2xl font-bold text-yellow-600">{meal.carbohydrates}g</div>
                <div className="text-sm text-gray-500">Carbs</div>
              </div>
              <div className="text-center">
                <div className="text-2xl font-bold text-red-600">{meal.fats}g</div>
                <div className="text-sm text-gray-500">Fats</div>
              </div>
            </div>

            <div className="flex items-center justify-between text-sm text-gray-500">
              <div className="flex items-center">
                <Clock className="h-4 w-4 mr-1" />
                {new Date(meal.consumedAt).toLocaleString()}
              </div>
              <div className="flex space-x-4">
                <span>Fiber: {meal.fiber}g</span>
                <span>Sugar: {meal.sugar}g</span>
              </div>
            </div>
          </div>
        ))}
      </div>

      {meals.length === 0 && (
        <div className="text-center py-12">
          <Utensils className="h-12 w-12 text-gray-400 mx-auto mb-4" />
          <h3 className="text-lg font-medium text-gray-900 mb-2">No meals tracked yet</h3>
          <p className="text-gray-600 mb-4">Start tracking your nutrition by adding your first meal!</p>
          <button
            onClick={() => setShowForm(true)}
            className="btn btn-primary"
          >
            <Plus className="h-4 w-4 mr-2" />
            Add Meal
          </button>
        </div>
      )}
    </div>
  );
};

export default MealTracker;

