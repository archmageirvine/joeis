package irvine.math.z;

/**
 * Bit patterns of integers in radix -2.
 * @author Gregory Morse
 */
public final class Negabinary {

  private static final long MASK = 0xAAAAAAAAAAAAAAAAL;

  private Negabinary() {
  }

  /**
   * Return the unsigned binary number having the same digits as n in base -2.
   * @param n integer
   * @return the encoded digits
   */
  public static Z bits(final Z n) {
    // Adding the odd-position mask complements precisely the negative places:
    // a signed positional value plus that mask is an ordinary binary value.
    final int width = Math.addExact(n.bitLength(), 3) & ~1;
    final Z mask = Z.ONE.shiftLeft(width).subtract(1).divide(3).multiply2();
    return n.add(mask).xor(mask);
  }

  /**
   * Count the digits equal to one, for a signed integer with at most 61 magnitude bits.
   * @param n integer
   * @return the digit sum
   */
  public static int digitSum(final long n) {
    return Long.bitCount((n + MASK) ^ MASK);
  }
}
