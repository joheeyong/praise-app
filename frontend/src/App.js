import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './App.css';

const API_URL = process.env.REACT_APP_API_URL || 'https://praise-backend-production.up.railway.app/api/praises';

function App() {
  const [praises, setPraises] = useState([]);
  const [form, setForm] = useState({ sender: '', receiver: '', message: '' });
  const [loading, setLoading] = useState(false);

  const fetchPraises = async () => {
    try {
      const res = await axios.get(API_URL);
      setPraises(res.data);
    } catch (err) {
      console.error('Failed to fetch praises', err);
    }
  };

  useEffect(() => {
    fetchPraises();
  }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!form.sender || !form.receiver || !form.message) return;
    setLoading(true);
    try {
      await axios.post(API_URL, form);
      setForm({ sender: '', receiver: '', message: '' });
      await fetchPraises();
    } catch (err) {
      console.error('Failed to send praise', err);
    } finally {
      setLoading(false);
    }
  };

  const formatDate = (dateStr) => {
    const date = new Date(dateStr);
    return date.toLocaleDateString('ko-KR', {
      month: 'long', day: 'numeric', hour: '2-digit', minute: '2-digit'
    });
  };

  return (
    <div className="app">
      <header className="header">
        <h1>칭찬해요</h1>
        <p>따뜻한 한마디를 전해보세요</p>
      </header>

      <form className="praise-form" onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="보내는 사람"
          value={form.sender}
          onChange={(e) => setForm({ ...form, sender: e.target.value })}
        />
        <input
          type="text"
          placeholder="받는 사람"
          value={form.receiver}
          onChange={(e) => setForm({ ...form, receiver: e.target.value })}
        />
        <textarea
          placeholder="칭찬 메시지를 작성해주세요"
          value={form.message}
          onChange={(e) => setForm({ ...form, message: e.target.value })}
          rows={3}
        />
        <button type="submit" disabled={loading}>
          {loading ? '전송 중...' : '칭찬 보내기'}
        </button>
      </form>

      <section className="praise-list">
        <h2>최근 칭찬 ({praises.length})</h2>
        {praises.length === 0 ? (
          <p className="empty">아직 칭찬이 없어요. 첫 번째 칭찬을 보내보세요!</p>
        ) : (
          praises.map((praise) => (
            <div key={praise.id} className="praise-card">
              <div className="praise-header">
                <span className="sender">{praise.sender}</span>
                <span className="arrow">→</span>
                <span className="receiver">{praise.receiver}</span>
              </div>
              <p className="praise-message">{praise.message}</p>
              <span className="praise-date">{formatDate(praise.createdAt)}</span>
            </div>
          ))
        )}
      </section>
    </div>
  );
}

export default App;
