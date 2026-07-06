import { BrowserRouter, Route, Routes } from "react-router";
import ProductsPage from "./ui/pages/ProductsPage/ProductsPage";
import Layout from "./ui/components/layout/Layout/Layout";
import HomePage from "./ui/pages/HomePage/HomePage";

const App = () => {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/" element={<Layout />}>
                    <Route index element={<HomePage />} />
                    <Route path="products" element={<ProductsPage />} />
                </Route>
            </Routes>
        </BrowserRouter>
    );
};

export default App;