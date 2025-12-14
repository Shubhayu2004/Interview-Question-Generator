import { useState } from 'react';
import QuestionForm from './components/QuestionForm';
import QuestionList from './components/QuestionList';
import { generateQuestions } from './services/questionService';
import './App.css';

function App() {
  const [questions, setQuestions] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [includeAnswers, setIncludeAnswers] = useState(false);

  const handleGenerate = async (formData) => {
    setLoading(true);
    setError(null);
    setIncludeAnswers(formData.includeAnswers);

    try {
      const response = await generateQuestions(
        formData.role,
        formData.topic,
        formData.difficulty,
        formData.includeAnswers
      );
      setQuestions(response);
    } catch (err) {
      const errorMessage = err.response?.data?.error || err.response?.data?.message || err.message || 'Failed to generate questions. Please try again.';
      setError(errorMessage);
      console.error('Error generating questions:', err);
      console.error('Error response data:', err.response?.data);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="app">
      <div className="container">
        <header className="app-header">
          <h1>Interview Question Generator</h1>
          <p>Generate customized interview questions for any job role</p>
        </header>

        <QuestionForm onSubmit={handleGenerate} loading={loading} />

        {error && (
          <div className="error-message">
            <strong>Error:</strong> {error}
          </div>
        )}

        {loading && (
          <div className="loading-message">
            <div className="spinner"></div>
            <p>Generating questions... This may take a few seconds.</p>
          </div>
        )}

        {questions && !loading && (
          <QuestionList questions={questions} includeAnswers={includeAnswers} />
        )}
      </div>
    </div>
  );
}

export default App;
