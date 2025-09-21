import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../../contexts/AuthContext';
import { Eye, EyeOff } from 'lucide-react';

const Register = () => {
  const [formData, setFormData] = useState({
    username: '',
    email: '',
    firstName: '',
    lastName: '',
    dateOfBirth: '',
    gender: '',
    height: '',
    weight: '',
    activityLevel: '',
    fitnessGoal: '',
    dietaryPreference: ''
  });
  const [password, setPassword] = useState('');
  const [showPassword, setShowPassword] = useState(false);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const [step, setStep] = useState(1);
  
  const { register, setPassword: setUserPassword } = useAuth();
  const navigate = useNavigate();

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      // Step 1: Register user
      if (step === 1) {
        const result = await register(formData);
        
        if (result.success) {
          setStep(2);
        } else {
          setError(result.error);
        }
      } 
      // Step 2: Set password
      else if (step === 2) {
        const result = await setUserPassword(formData.id, password);
        
        if (result.success) {
          navigate('/login');
        } else {
          setError(result.error);
        }
      }
    } catch (err) {
      setError('An unexpected error occurred');
    }
    
    setLoading(false);
  };

  const renderStep1 = () => (
    <div className="space-y-4">
      <div className="grid grid-cols-2 gap-4">
        <div>
          <label htmlFor="firstName" className="form-label">
            First Name *
          </label>
          <input
            id="firstName"
            name="firstName"
            type="text"
            required
            className="form-input"
            value={formData.firstName}
            onChange={handleChange}
          />
        </div>
        <div>
          <label htmlFor="lastName" className="form-label">
            Last Name *
          </label>
          <input
            id="lastName"
            name="lastName"
            type="text"
            required
            className="form-input"
            value={formData.lastName}
            onChange={handleChange}
          />
        </div>
      </div>

      <div>
        <label htmlFor="username" className="form-label">
          Username *
        </label>
        <input
          id="username"
          name="username"
          type="text"
          required
          className="form-input"
          value={formData.username}
          onChange={handleChange}
        />
      </div>

      <div>
        <label htmlFor="email" className="form-label">
          Email *
        </label>
        <input
          id="email"
          name="email"
          type="email"
          required
          className="form-input"
          value={formData.email}
          onChange={handleChange}
        />
      </div>

      <div>
        <label htmlFor="dateOfBirth" className="form-label">
          Date of Birth *
        </label>
        <input
          id="dateOfBirth"
          name="dateOfBirth"
          type="date"
          required
          className="form-input"
          value={formData.dateOfBirth}
          onChange={handleChange}
        />
      </div>

      <div>
        <label htmlFor="gender" className="form-label">
          Gender *
        </label>
        <select
          id="gender"
          name="gender"
          required
          className="form-select"
          value={formData.gender}
          onChange={handleChange}
        >
          <option value="">Select gender</option>
          <option value="male">Male</option>
          <option value="female">Female</option>
          <option value="other">Other</option>
        </select>
      </div>

      <div className="grid grid-cols-2 gap-4">
        <div>
          <label htmlFor="height" className="form-label">
            Height (cm) *
          </label>
          <input
            id="height"
            name="height"
            type="number"
            required
            className="form-input"
            value={formData.height}
            onChange={handleChange}
          />
        </div>
        <div>
          <label htmlFor="weight" className="form-label">
            Weight (kg) *
          </label>
          <input
            id="weight"
            name="weight"
            type="number"
            required
            className="form-input"
            value={formData.weight}
            onChange={handleChange}
          />
        </div>
      </div>

      <div>
        <label htmlFor="activityLevel" className="form-label">
          Activity Level *
        </label>
        <select
          id="activityLevel"
          name="activityLevel"
          required
          className="form-select"
          value={formData.activityLevel}
          onChange={handleChange}
        >
          <option value="">Select activity level</option>
          <option value="sedentary">Sedentary (little to no exercise)</option>
          <option value="lightly_active">Lightly Active (light exercise 1-3 days/week)</option>
          <option value="moderately_active">Moderately Active (moderate exercise 3-5 days/week)</option>
          <option value="very_active">Very Active (hard exercise 6-7 days/week)</option>
          <option value="extremely_active">Extremely Active (very hard exercise, physical job)</option>
        </select>
      </div>

      <div>
        <label htmlFor="fitnessGoal" className="form-label">
          Fitness Goal *
        </label>
        <select
          id="fitnessGoal"
          name="fitnessGoal"
          required
          className="form-select"
          value={formData.fitnessGoal}
          onChange={handleChange}
        >
          <option value="">Select fitness goal</option>
          <option value="weight_loss">Weight Loss</option>
          <option value="weight_gain">Weight Gain</option>
          <option value="muscle_gain">Muscle Gain</option>
          <option value="maintenance">Maintenance</option>
        </select>
      </div>

      <div>
        <label htmlFor="dietaryPreference" className="form-label">
          Dietary Preference *
        </label>
        <select
          id="dietaryPreference"
          name="dietaryPreference"
          required
          className="form-select"
          value={formData.dietaryPreference}
          onChange={handleChange}
        >
          <option value="">Select dietary preference</option>
          <option value="omnivore">Omnivore</option>
          <option value="vegetarian">Vegetarian</option>
          <option value="vegan">Vegan</option>
          <option value="pescatarian">Pescatarian</option>
        </select>
      </div>
    </div>
  );

  const renderStep2 = () => (
    <div className="space-y-4">
      <div className="text-center">
        <h3 className="text-lg font-semibold text-gray-900">Set Your Password</h3>
        <p className="text-sm text-gray-600 mt-2">
          Choose a secure password for your account
        </p>
      </div>

      <div>
        <label htmlFor="password" className="form-label">
          Password *
        </label>
        <div className="relative">
          <input
            id="password"
            name="password"
            type={showPassword ? 'text' : 'password'}
            required
            className="form-input pr-10"
            placeholder="Enter your password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
          />
          <button
            type="button"
            className="absolute inset-y-0 right-0 pr-3 flex items-center"
            onClick={() => setShowPassword(!showPassword)}
          >
            {showPassword ? (
              <EyeOff className="h-4 w-4 text-gray-400" />
            ) : (
              <Eye className="h-4 w-4 text-gray-400" />
            )}
          </button>
        </div>
      </div>
    </div>
  );

  return (
    <div className="min-h-screen flex items-center justify-center bg-gray-50 py-12 px-4 sm:px-6 lg:px-8">
      <div className="max-w-md w-full space-y-8">
        <div>
          <h2 className="mt-6 text-center text-3xl font-bold text-gray-900">
            Create your FitTrack account
          </h2>
          <p className="mt-2 text-center text-sm text-gray-600">
            Step {step} of 2
          </p>
        </div>
        
        <form className="mt-8 space-y-6" onSubmit={handleSubmit}>
          {step === 1 ? renderStep1() : renderStep2()}

          {error && (
            <div className="text-red-600 text-sm text-center bg-red-50 p-3 rounded-lg">
              {error}
            </div>
          )}

          <div className="flex space-x-4">
            {step === 2 && (
              <button
                type="button"
                onClick={() => setStep(1)}
                className="btn btn-secondary flex-1"
              >
                Back
              </button>
            )}
            <button
              type="submit"
              disabled={loading}
              className="btn btn-primary flex-1"
            >
              {loading ? 'Processing...' : step === 1 ? 'Continue' : 'Complete Registration'}
            </button>
          </div>

          <div className="text-center">
            <p className="text-sm text-gray-600">
              Already have an account?{' '}
              <Link
                to="/login"
                className="font-medium text-blue-600 hover:text-blue-500"
              >
                Sign in
              </Link>
            </p>
          </div>
        </form>
      </div>
    </div>
  );
};

export default Register;

