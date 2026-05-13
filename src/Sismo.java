
    public class Sismo {
        private float magnitud;
        private String region;
        private String epicentro;

        public Sismo(float magnitud, String region, String epicentro) {
            this.magnitud = magnitud;
            this.region = region;
            this.epicentro = epicentro;
        }

        @Override
        public String toString() {
            return "Sismo{" + "magnitud= " + magnitud + ", region= " + region + '\'' + ",epicentro='" + epicentro + '\'' +'}';
        }
    }

