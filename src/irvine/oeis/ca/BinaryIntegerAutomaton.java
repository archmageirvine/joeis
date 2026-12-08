package irvine.oeis.ca;

import irvine.math.z.Z;

/**
 * Bitwise application of a rule table to a nonnegative binary integer.
 * @author Gregory Morse
 */
public final class BinaryIntegerAutomaton {
  private BinaryIntegerAutomaton() { }

  /**
   * Apply a rule to the successive least significant windows.
   * @param n input
   * @param width number of input bits per window
   * @param rule rule table, with bit zero unset
   * @return the encoded output
   */
  public static Z local(final Z n, final int width, final Z rule) {
    final int mask = (1 << width) - 1;
    Z result = Z.ZERO;
    Z remaining = n;
    for (int k = 0; !remaining.isZero(); ++k, remaining = remaining.divide2()) {
      if (rule.testBit(remaining.intValue() & mask)) {
        result = result.setBit(k);
      }
    }
    return result;
  }

  /**
   * Use the population of each successive binary suffix as the rule index.
   * @param n input
   * @param rule rule table, with bit zero unset
   * @return the encoded output
   */
  public static Z suffixPopulation(final Z n, final Z rule) {
    int population = n.bitCount();
    Z result = Z.ZERO;
    for (int k = 0; k < n.bitLength(); ++k) {
      if (rule.testBit(population)) {
        result = result.setBit(k);
      }
      if (n.testBit(k)) {
        --population;
      }
    }
    return result;
  }
}
