import api from './api';

export const generateQuestions = async (role, topic, difficulty, includeAnswers = false) => {
  const response = await api.post('/questions/generate', {
    role,
    topic,
    difficulty,
    includeAnswers,
  });
  return response.data;
};

