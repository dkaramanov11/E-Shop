import {Link} from "react-router";

const Header = () => {
    return (
        <header>
            <nav>
                <Link to="/">Home</Link>
                {" | "}
                <Link to="/products">Products</Link>
            </nav>
        </header>
    );
};

export default Header;