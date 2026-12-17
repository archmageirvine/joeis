package irvine.oeis.a208;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A208130 Numbers that when expressed in decimal are equal to the sum of the digits sorted into nondecreasing order and raised to the powers 1, 2, 3, ...
 * @author Georg Fischer
 */
public class A208130 extends FiniteSequence {

  private static void search(final TreeSet<Z> terms, final char[] digits, final Z[][] powers, final int k, final int max, final Z sum, final Z lower) {
    if (k == 0) {
      final char[] actual = sum.toString().toCharArray();
      Arrays.sort(actual);
      if (Arrays.equals(actual, digits)) {
        terms.add(sum);
      }
      return;
    }
    for (int d = max; d >= 0; --d) {
      // The remaining digits do not exceed d, nor do their exponents exceed k.
      if (sum.add(powers[k][d].multiply(k)).compareTo(lower) < 0) {
        break;
      }
      digits[k - 1] = (char) ('0' + d);
      search(terms, digits, powers, k - 1, d, sum.add(powers[k][d]), lower);
    }
  }

  private static TreeSet<Z> values() {
    final TreeSet<Z> terms = new TreeSet<>();
    // 9 + ... + 9^n < 10^(n-1) for n >= 23.
    final Z[][] powers = new Z[23][10];
    for (int n = 1; n <= 22; ++n) {
      for (int d = 0; d <= 9; ++d) {
        powers[n][d] = Z.valueOf(d).pow(n);
      }
      search(terms, new char[n], powers, n, 9, Z.ZERO, Z.TEN.pow(n - 1));
    }
    return terms;
  }

  /** Construct the sequence. */
  public A208130() {
    super(1, FINITE, values());
  }
}
