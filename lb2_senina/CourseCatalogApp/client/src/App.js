import React, { useState } from "react";
import CourseCard from "./components/CourseCard";
import "./App.css";

function App() {
  const [courses, setCourses] = useState([
    {
      id: 1,
      title: "JavaScript для початківців",
      description: "Опановуй основи JS та навчися створювати інтерактивні сайти.",
      rating: 4.5,
      reviews: [
        { text: "Чудово!", rating: 5 },
        { text: "Дуже корисний курс", rating: 4 }
      ],
    },
    {
      id: 2,
      title: "React з нуля",
      description: "Створюй сучасні SPA додатки на React.",
      rating: 4.7,
      reviews: [
        { text: "Інформативно", rating: 5 },
        { text: "Чудові приклади", rating: 4 }
      ],
    },
  ]);

  const enroll = (id) => {
    alert(`Ви записалися на курс: ${courses.find(c => c.id === id).title}`);
  };

  // 🔥 добавление отзыва
  const addReview = (courseId, text, rating) => {
    setCourses(prev =>
      prev.map(course => {
        if (course.id === courseId) {
          const newReviews = [...course.reviews, { text, rating }];

          const avgRating =
            newReviews.reduce((sum, r) => sum + r.rating, 0) /
            newReviews.length;

          return {
            ...course,
            reviews: newReviews,
            rating: avgRating.toFixed(1),
          };
        }
        return course;
      })
    );
  };

  return (
    <div className="app">
      <header>
        <h1>Каталог курсів</h1>
      </header>

      <div className="courses-list">
        {courses.map(course => (
          <CourseCard
            key={course.id}
            course={course}
            onEnroll={enroll}
            onAddReview={addReview}
          />
        ))}
      </div>
    </div>
  );
}

export default App;
