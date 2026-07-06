import Products from "../../components/products/Products/Products";
import useProducts from "../../../hooks/useProducts";

const ProductsPage = () => {

    const { products, loading } = useProducts();

    if (loading) {
        return <p>Loading...</p>;
    }

    return (
        <Products products={products} />
    );
};

export default ProductsPage;