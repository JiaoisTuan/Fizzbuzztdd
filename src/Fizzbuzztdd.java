public class Fizzbuzztdd{

    public static String translate(int number) {

        if (number <= 0) {
            return "invalid";
        }

        String result = "";
        String str = String.valueOf(number);

        // Fizz
        if (number % 3 == 0 || str.contains("3")) {
            result += "Fizz";
        }

        // Buzz
        if (number % 5 == 0 || str.contains("5")) {
            result += "Buzz";
        }

        // Nếu không phải Fizz/Buzz → đọc số
        if (result.equals("")) {

            if (number < 10) {
                switch (number) {
                    case 0: return "không";
                    case 1: return "một";
                    case 2: return "hai";
                    case 3: return "ba";
                    case 4: return "bốn";
                    case 5: return "năm";
                    case 6: return "sáu";
                    case 7: return "bảy";
                    case 8: return "tám";
                    case 9: return "chín";
                }
            } else {
                int tens = number / 10;
                int ones = number % 10;

                return readOneDigit(tens) + " " + readOneDigit(ones);
            }
        }

        return result;
    }
    private static String readOneDigit(int digit) {
        switch (digit) {
            case 0: return "không";
            case 1: return "một";
            case 2: return "hai";
            case 3: return "ba";
            case 4: return "bốn";
            case 5: return "năm";
            case 6: return "sáu";
            case 7: return "bảy";
            case 8: return "tám";
            case 9: return "chín";
            default: return "";
        }
    }
}