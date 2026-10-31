import { StrictMode } from 'react';
import { createRoot } from 'react-dom/client';
import './index.css';
import App from './App.jsx';
import { createBrowserRouter, RouterProvider } from 'react-router-dom';
import About from './components/About.jsx';
import Contact, { contactLoader } from './components/Contact.jsx';
import Login, { loginAction } from './components/Login.jsx';
import Cart from './components/Cart.jsx';
import Home from './components/Home.jsx';
import ErrorPage from './components/ErrorPage.jsx';
import { productsLoader } from './components/Home.jsx';
import { contactAction } from './components/Contact.jsx';
import { ToastContainer, Bounce } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';
import ProductDetail from './components/ProductDetail.jsx';
import CheckoutForm from './components/CheckoutForm.jsx';
import ProtectedRoute from './components/ProtectedRoute.jsx';
import Profile, {
  profileAction,
  profileLoader,
} from './components/Profile.jsx';
import Orders, { ordersLoader } from './components/Orders.jsx';
import AdminOrders, {
  adminOrdersLoader,
} from './components/admin/AdminOrders.jsx';
import Messages, { messagesLoader } from './components/admin/Messages.jsx';
import Register, { registerAction } from './components/Register.jsx';
import { loadStripe } from '@stripe/stripe-js';
import { Elements } from '@stripe/react-stripe-js';
import OrderSuccess from './components/OrderSuccess.jsx';

import store from './store/store.js';
import { Provider } from 'react-redux';

const stripePromise = loadStripe(
  'pk_test_51UVIPWGw66fwO6Pwrz55eDnF2hK3jbLNR4fqTQUPtswRZtg3HzpoKtDywsqvd0rzjdw7yibOuHvevtqo3wO7ho5U00HQGXavlk',
);

const appRouter = createBrowserRouter([
  {
    path: '/',
    element: <App />,
    errorElement: <ErrorPage />,
    children: [
      {
        index: true,
        element: <Home />,
        loader: productsLoader,
      },
      {
        path: '/home',
        element: <Home />,
        loader: productsLoader,
      },
      {
        path: '/about',
        element: <About />,
      },
      {
        path: '/contact',
        element: <Contact />,
        action: contactAction,
        loader: contactLoader,
      },
      {
        path: '/login',
        element: <Login />,
        action: loginAction,
      },
      {
        path: '/register',
        element: <Register />,
        action: registerAction,
      },
      {
        path: '/cart',
        element: <Cart />,
      },

      {
        path: '/products/:productId',
        element: <ProductDetail />,
      },
      {
        element: <ProtectedRoute />,
        children: [
          {
            path: '/checkout',
            element: <CheckoutForm />,
          },
          {
            path: '/order-success',
            element: <OrderSuccess />,
          },
          {
            path: '/profile',
            element: <Profile />,
            loader: profileLoader,
            action: profileAction,
            shouldRevalidate: ({ actionResult }) => !actionResult?.success,
          },
          {
            path: '/orders',
            element: <Orders />,
            loader: ordersLoader,
          },
          {
            path: '/admin/orders',
            element: <AdminOrders />,
            loader: adminOrdersLoader,
          },
          {
            path: '/admin/messages',
            element: <Messages />,
            loader: messagesLoader,
          },
        ],
      },
    ],
  },
]);

const initialCartContext = {
  cart: [],
  setCart: () => {},
  addToCart: () => {
    console.log('product is added to cart');
  },
  removeFromCart: () => {},
  totalQuantity: 5,
};

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <Elements stripe={stripePromise}>
      <Provider store={store}>
        <RouterProvider router={appRouter} />
      </Provider>

      <ToastContainer
        position="top-center"
        autoClose={3000}
        hideProgressBar={false}
        newestOnTop={false}
        draggable
        pauseOnHover
        theme={localStorage.getItem('theme') === 'dark' ? 'dark' : 'light'}
        transition={Bounce}
      />
    </Elements>
  </StrictMode>,
);
