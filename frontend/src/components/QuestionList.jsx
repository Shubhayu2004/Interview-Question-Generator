import QuestionCard from './QuestionCard';
import './QuestionList.css';

function QuestionList({ questions, includeAnswers }) {
  const { technical = [], behavioral = [] } = questions || {};

  const handleDownloadAll = () => {
    let content = 'Interview Questions\n';
    content += '='.repeat(50) + '\n\n';

    if (technical.length > 0) {
      content += 'TECHNICAL QUESTIONS\n';
      content += '-'.repeat(50) + '\n\n';
      technical.forEach((q, index) => {
        content += `${index + 1}. ${q.question}\n`;
        if (includeAnswers && q.answer) {
          content += `   Answer: ${q.answer}\n`;
        }
        content += '\n';
      });
    }

    if (behavioral.length > 0) {
      content += '\nBEHAVIORAL QUESTIONS\n';
      content += '-'.repeat(50) + '\n\n';
      behavioral.forEach((q, index) => {
        content += `${index + 1}. ${q.question}\n`;
        if (includeAnswers && q.answer) {
          content += `   Answer: ${q.answer}\n`;
        }
        content += '\n';
      });
    }

    const blob = new Blob([content], { type: 'text/plain' });
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'interview-questions.txt';
    document.body.appendChild(a);
    a.click();
    document.body.removeChild(a);
    URL.revokeObjectURL(url);
  };

  const handleDownloadJSON = () => {
    const data = { technical, behavioral };
    const json = JSON.stringify(data, null, 2);
    const blob = new Blob([json], { type: 'application/json' });
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'interview-questions.json';
    document.body.appendChild(a);
    a.click();
    document.body.removeChild(a);
    URL.revokeObjectURL(url);
  };

  if (!questions || (technical.length === 0 && behavioral.length === 0)) {
    return null;
  }

  return (
    <div className="question-list">
      <div className="question-list-header">
        <h2>Generated Questions</h2>
        <div className="download-buttons">
          <button onClick={handleDownloadAll} className="download-button">
            📥 Download Text
          </button>
          <button onClick={handleDownloadJSON} className="download-button">
            📥 Download JSON
          </button>
        </div>
      </div>

      {technical.length > 0 && (
        <div className="question-section">
          <h3 className="section-title">Technical Questions ({technical.length})</h3>
          <div className="questions-grid">
            {technical.map((q, index) => (
              <QuestionCard
                key={index}
                question={q.question}
                answer={q.answer}
                type="Technical"
              />
            ))}
          </div>
        </div>
      )}

      {behavioral.length > 0 && (
        <div className="question-section">
          <h3 className="section-title">Behavioral Questions ({behavioral.length})</h3>
          <div className="questions-grid">
            {behavioral.map((q, index) => (
              <QuestionCard
                key={index}
                question={q.question}
                answer={q.answer}
                type="Behavioral"
              />
            ))}
          </div>
        </div>
      )}
    </div>
  );
}

export default QuestionList;

