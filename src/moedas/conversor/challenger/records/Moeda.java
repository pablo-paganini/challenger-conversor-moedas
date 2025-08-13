package moedas.conversor.challenger;

public record Moeda(String base_code, String target_code,
                    String conversion_result, String time_last_update_utc,
                    String time_next_update_utc) {
    @Override
    public String toString() {
        return String.format("[%s] EQUIVALE AO VALOR %s [%s]", base_code,
                conversion_result, target_code);
    }
}
