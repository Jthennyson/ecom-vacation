# 🏖️ E-Commerce Vacation Package Booking System

A full-stack web application for booking vacation packages with integrated excursions. Built with **Spring Boot** microservices backend and **Angular** frontend, featuring secure user authentication, shopping cart functionality, and comprehensive order management.

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green) ![Angular](https://img.shields.io/badge/Angular-14-red) ![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)

## 🚀 Features

### Vacation Package Catalog
- Browse and search vacation destinations
- View detailed package information including pricing and availability
- Filter packages by location, price, and dates

### Shopping Cart
- Add/remove vacation packages and excursions
- Update quantities and view real-time pricing
- Persistent cart storage across sessions

### Secure Checkout
- Complete booking process with order validation
- Customer information management
- Order confirmation with tracking

### User Authentication
- Secure login and account management
- Password encryption and validation
- Session management

### Admin Dashboard
- Manage vacation packages and inventory
- Track customer orders and bookings
- Monitor system analytics

### MySQL Database
- Persistent data storage with relational database design
- Optimized queries for performance
- Transaction management for data integrity

### REST API Architecture
- Clean API endpoints following REST principles
- JSON data format for seamless communication
- Comprehensive error handling

### MVC Pattern
- Well-structured codebase with Model-View-Controller architecture
- Separation of concerns for maintainability
- Modular design for scalability

## 🛠️ Tech Stack

### Backend
- **Java 17** - Programming language
- **Spring Boot 3.x** - Application framework
- **Spring Data JPA** - Data persistence
- **Spring Security** - Authentication & authorization
- **Maven** - Dependency management
- **Hibernate** - ORM framework

### Frontend
- **Angular 14** - Frontend framework
- **TypeScript** - Type-safe JavaScript
- **RxJS** - Reactive programming
- **Angular Material** - UI components
- **HTML5/CSS3** - Markup and styling

### Database
- **MySQL 8.0** - Relational database
- **MySQL Workbench** - Database management

### Tools & DevOps
- **Docker** - Containerization
- **Git** - Version control
- **IntelliJ IDEA** - IDE
- **Postman** - API testing

## 📋 Prerequisites

Before running this application, ensure you have the following installed:

- **Java Development Kit (JDK) 17** or higher
- **Node.js** (v16+) and **npm**
- **MySQL Server 8.0** or higher
- **Maven 3.8+**
- **Angular CLI** (`npm install -g @angular/cli`)

## 🔧 Installation & Setup

### 1. Clone the repository

```bash
git clone https://github.com/Jthennyson/ecom-vacation.git
cd ecom-vacation
```

### 2. Configure MySQL Database

Create a MySQL database and update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/vacation_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Build and Run Backend

```bash
# Build the project
mvn clean install

# Run the Spring Boot application
mvn spring-boot:run
```

The backend server will start on `http://localhost:8080`

### 4. Run Angular Frontend

```bash
cd angular-frontend
npm install
ng serve
```

The frontend will be available at `http://localhost:4200`

## 🌐 API Endpoints

### Vacation Packages
- `GET /api/vacations` - Get all vacation packages
- `GET /api/vacations/{id}` - Get vacation by ID
- `POST /api/vacations` - Create new vacation package (Admin)
- `PUT /api/vacations/{id}` - Update vacation package (Admin)
- `DELETE /api/vacations/{id}` - Delete vacation package (Admin)

### Shopping Cart
- `GET /api/cart` - Get current cart
- `POST /api/cart/add` - Add item to cart
- `PUT /api/cart/update/{id}` - Update cart item
- `DELETE /api/cart/remove/{id}` - Remove item from cart

### Orders
- `POST /api/checkout` - Complete purchase
- `GET /api/orders` - Get user orders
- `GET /api/orders/{id}` - Get order details

## 📊 Database Schema

The application uses a normalized relational database with the following main entities:

- **Vacation** - Stores vacation package details
- **Excursion** - Manages available excursions
- **Customer** - User account information
- **Cart** - Shopping cart data
- **CartItem** - Individual cart items
- **Country** - Geographic locations
- **Division** - State/province information

## 🎯 Key Learning Outcomes

- Full-stack application development with Spring Boot and Angular
- RESTful API design and implementation
- Database design and JPA/Hibernate ORM
- Frontend-backend integration
- Secure authentication and authorization
- Shopping cart and e-commerce functionality
- Docker containerization
- Version control with Git

## 📝 Future Enhancements

- [ ] Payment gateway integration (Stripe/PayPal)
- [ ] Email notifications for bookings
- [ ] Advanced search and filtering
- [ ] Customer reviews and ratings
- [ ] Multi-language support (i18n)
- [ ] Mobile responsive design improvements
- [ ] CI/CD pipeline setup

## 👨‍💻 Author

**Jean Thennyson Altenor**
- LinkedIn: [jean-thennyson-altenor](https://linkedin.com/in/jean-thennyson-altenor-19b648324)
- GitHub: [@Jthennyson](https://github.com/Jthennyson)

## 📄 License

This project is for educational and portfolio purposes.

## 🙏 Acknowledgments

- Western Governors University for project guidance
- Spring Boot and Angular communities for excellent documentation
- All contributors and reviewers

---

⭐ If you find this project helpful, please consider giving it a star!
