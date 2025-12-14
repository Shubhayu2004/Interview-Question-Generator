import { useState } from 'react';
import './QuestionCard.css';

function QuestionCard({ question, answer, type }) {
  const [showAnswer, setShowAnswer] = useState(false);

  const handleCopy = () => {
    let textToCopy = question;
    if (answer && showAnswer) {
      textToCopy += '\n\nAnswer: ' + answer;
    }
    navigator.clipboard.writeText(textToCopy).then(() => {
      alert('Copied to clipboard!');
    });
  };

  return (
    <div className="question-card">
      <div className="question-header">
        <span className={`question-type-badge ${type.toLowerCase()}`}>
          {type}
        </span>
        <button className="copy-button" onClick={handleCopy} title="Copy question">
          📋 Copy
        </button>
      </div>
      
      <div className="question-content">
        <p className="question-text">{question}</p>
        
        {answer && (
          <div className="answer-section">
            <button
              className="toggle-answer-button"
              onClick={() => setShowAnswer(!showAnswer)}
            >
              {showAnswer ? '▼ Hide Answer' : '▶ Show Answer'}
            </button>
            
            {showAnswer && (
              <div className="answer-content">
                <strong>Answer:</strong>
                <p>{answer}</p>
              </div>
            )}
          </div>
        )}
      </div>
    </div>
  );
}

export default QuestionCard;

