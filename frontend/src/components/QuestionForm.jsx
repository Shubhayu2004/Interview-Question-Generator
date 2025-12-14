import { useState } from 'react';
import './QuestionForm.css';

function QuestionForm({ onSubmit, loading }) {
  const [role, setRole] = useState('');
  const [topic, setTopic] = useState('');
  const [difficulty, setDifficulty] = useState('MEDIUM');
  const [includeAnswers, setIncludeAnswers] = useState(false);

  const handleSubmit = (e) => {
    e.preventDefault();
    onSubmit({ role, topic, difficulty, includeAnswers });
  };

  return (
    <form className="question-form" onSubmit={handleSubmit}>
      <div className="form-group">
        <label htmlFor="role">Job Role</label>
        <input
          type="text"
          id="role"
          value={role}
          onChange={(e) => setRole(e.target.value)}
          placeholder="e.g., Software Engineer, Data Scientist"
          required
          disabled={loading}
        />
      </div>

      <div className="form-group">
        <label htmlFor="topic">Topic</label>
        <input
          type="text"
          id="topic"
          value={topic}
          onChange={(e) => setTopic(e.target.value)}
          placeholder="e.g., Java, Machine Learning, React"
          required
          disabled={loading}
        />
      </div>

      <div className="form-group">
        <label htmlFor="difficulty">Difficulty</label>
        <select
          id="difficulty"
          value={difficulty}
          onChange={(e) => setDifficulty(e.target.value)}
          disabled={loading}
        >
          <option value="EASY">Easy</option>
          <option value="MEDIUM">Medium</option>
          <option value="HARD">Hard</option>
        </select>
      </div>

      <div className="form-group checkbox-group">
        <label>
          <input
            type="checkbox"
            checked={includeAnswers}
            onChange={(e) => setIncludeAnswers(e.target.checked)}
            disabled={loading}
          />
          Include sample answers
        </label>
      </div>

      <button type="submit" className="generate-button" disabled={loading}>
        {loading ? 'Generating...' : 'Generate Questions'}
      </button>
    </form>
  );
}

export default QuestionForm;

