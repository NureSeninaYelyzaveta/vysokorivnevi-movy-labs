import React, { useState } from "react";
import "./CourseCard.css";

function CourseCard({ course, onEnroll, onAddReview }) {
  const [text, setText] = useState("");
  const [rating, setRating] = useState(5);

  const handleSubmit = () => {
    if (!text) return;

    onAddReview(course.id, text, Number(rating));
    setText("");
    setRating(5);
  };

  return (
    <div className="course-card">
      <h2>{course.title}</h2>
      <p>{course.description}</p>

      <p>Рейтинг: {course.rating} ⭐</p>

      <h4>Відгуки:</h4>
      {course.reviews.map((r, index) => (
        <p key={index}>
          {r.text} ({r.rating}⭐)
        </p>
      ))}

      <button onClick={() => onEnroll(course.id)}>
        Записатися
      </button>

      <div className="review-form">
        <h4>Додати відгук</h4>

        <input
          type="text"
          placeholder="Ваш відгук"
          value={text}
          onChange={(e) => setText(e.target.value)}
        />

        <select value={rating} onChange={(e) => setRating(e.target.value)}>
          <option value="5">5 ⭐</option>
          <option value="4">4 ⭐</option>
          <option value="3">3 ⭐</option>
          <option value="2">2 ⭐</option>
          <option value="1">1 ⭐</option>
        </select>

        <button onClick={handleSubmit}>
          Додати
        </button>
      </div>
    </div>
  );
}

export default CourseCard;