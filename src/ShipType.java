public enum ShipType {
    BOAT,
    BARCAS,
    SHIP;


    @Override
    public String toString() {
        switch (this){
            case BOAT -> {
                return "лодка";
            }
            case BARCAS -> {
                return "баркас";
            }
            case SHIP -> {
                return "корабль";
            }
        }
        return null;
    }
}
