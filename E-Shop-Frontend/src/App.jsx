import { BrowserRouter, Route, Routes } from "react-router";
import ProductsPage from "./ui/pages/ProductsPage/ProductsPage";
import Layout from "./ui/components/layout/Layout/Layout";
import HomePage from "./ui/pages/HomePage/HomePage";
import ProductDetails from "./ui/components/products/ProductDetails/ProductDetails.jsx";

const App = () => {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/" element={<Layout />}>
                    <Route index element={<HomePage />} />
                    <Route path="products" element={<ProductsPage />} />
                    <Route path="products/:id" element={<ProductDetails/>}/>
                </Route>
            </Routes>
        </BrowserRouter>
    );
};

export default App;