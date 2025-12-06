public enum WorldSide {
    North,
    South,
    East,
    West,
    NorthEast,
    NorthWest,
    SouthEast,
    SouthWest,
    ;

    @Override
    public String toString() {
        switch (this) {
            case North -> {
                return "север";
            }
            case South -> {
                return "юг";
            }
            case East -> {
                return "восток";
            }
            case West -> {
                return "запад";
            }
            case NorthEast -> {
                return "северо-восток";
            }
            case NorthWest -> {
                return "северо-запад";
            }
            case SouthEast -> {
                return "юго-восток";
            }
            case SouthWest -> {
                return "юго-запад";
            }

        }
        return null;
    }
}

