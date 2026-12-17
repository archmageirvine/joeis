package irvine.oeis;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Numbers whose decimal substrings of a given minimum length must be prime.
 * @author Gregory Morse
 */
public class PrimeSubstringSequence extends FiniteSequence {

  private static boolean accept(final Z value, final boolean allowOne, final boolean reverse) {
    return (allowOne && Z.ONE.equals(value))
      || (value.isProbablePrime() && (!reverse || Functions.REVERSE.z(value).isProbablePrime()));
  }

  /**
   * Construct the sequence.
   * @param length minimum length of substrings tested
   * @param digits minimum length of terms returned
   * @param allowOne also accept 1
   * @param reverse also test reversed substrings
   */
  protected PrimeSubstringSequence(final int length, final int digits, final boolean allowOne, final boolean reverse) {
    super(1, FINITE, new Z[0]);
    final Z lower = Z.TEN.pow(length - 1);
    final Z upper = lower.multiply(10);
    final Z start = Z.TEN.pow(digits - 1);
    TreeSet<Z> row = new TreeSet<>();
    for (Z n = lower; n.compareTo(upper) < 0; n = n.add(1)) {
      if (accept(n, allowOne, reverse)) {
        row.add(n);
      }
    }
    Z modulus = lower;
    while (!row.isEmpty()) {
      final TreeSet<Z> next = new TreeSet<>();
      for (final Z n : row) {
        if (n.compareTo(start) >= 0) {
          add(n);
        }
        // Every proper substring occurs in the prefix or suffix of length one less.
        final Z suffix = n.mod(modulus).multiply(10);
        for (int d = 1; d <= 9; d += 2) {
          if (row.contains(suffix.add(d))) {
            final Z t = n.multiply(10).add(d);
            if (accept(t, allowOne, reverse)) {
              next.add(t);
            }
          }
        }
      }
      modulus = modulus.multiply(10);
      row = next;
    }
  }
}
