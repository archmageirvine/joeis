package irvine.oeis.transform;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts arrays whose antidiagonals are independently unimodal.
 * @author Gregory Morse
 */
public final class UnimodalAntidiagonals {

  private UnimodalAntidiagonals() { }

  private static Z words(final long length, final int bound) {
    Z result = Z.ONE;
    for (int h = 1; h <= bound; ++h) {
      result = result.add(Binomial.binomial(length + 2L * h - 1, 2L * h));
    }
    return result;
  }

  /**
   * Return the number of arrays having the given dimensions.
   * @param rows number of rows
   * @param columns number of columns
   * @param bound maximum entry
   * @return the number of arrays
   */
  public static Z count(final long rows, final long columns, final int bound) {
    final long shortSide = Math.min(rows, columns);
    if (shortSide < 1) {
      return Z.ZERO;
    }
    Z result = words(shortSide, bound).pow(Math.abs(rows - columns) + 1);
    for (long length = 1; length < shortSide; ++length) {
      result = result.multiply(words(length, bound).square());
    }
    return result;
  }
}
