package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * Pandigital numbers containing every product of a fixed number of adjacent digits.
 * @author Gregory Morse
 */
public class PandigitalProducts extends FiniteSequence {

  private static boolean contains(final int[] digits, final int[] position, int product) {
    final int base = digits.length;
    int k = position[product % base];
    while ((product /= base) != 0) {
      if (--k < 0 || digits[k] != product % base) {
        return false;
      }
    }
    return true;
  }

  private static boolean accept(final int[] digits, final int[] position, final int width) {
    for (int k = 0; k < digits.length; ++k) {
      position[digits[k]] = k;
    }
    for (int k = width; k <= digits.length; ++k) {
      int product = 1;
      for (int j = k - width; j < k; ++j) {
        product *= digits[j];
      }
      if (!contains(digits, position, product)) {
        return false;
      }
    }
    return true;
  }

  /**
   * Construct the sequence, writing the digits in the specified base.
   * @param base digit base (2 through 10)
   * @param width number of adjacent digits
   */
  protected PandigitalProducts(final int base, final int width) {
    super(1, FINITE, new Z[0]);
    if (base < 2 || base > 10 || width < 1 || width > base) {
      throw new IllegalArgumentException();
    }
    final Permutation perm = new Permutation(base);
    final int[] position = new int[base];
    int[] digits;
    while ((digits = perm.next()) != null) {
      if (digits[0] != 0 && accept(digits, position, width)) {
        long n = 0;
        for (final int d : digits) {
          n = 10 * n + d;
        }
        add(Z.valueOf(n));
      }
    }
  }
}
