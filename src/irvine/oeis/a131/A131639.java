package irvine.oeis.a131;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A131639 Numbers n such that the sum of all numbers formed by deleting one digit from n is equal to n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A131639 extends FiniteSequence {

  // In the deletion sum minus n, the coefficient of the digit
  // in position i (from the right, i >= 1) is (10(d-2)-9i)*10^(i-1).
  // Determine the digits from low to high by divisibility by 10.
  private static void search(final TreeSet<Z> values, final int d, final int i, final int carry, final long place, final long n) {
    for (int digit = 0; digit < 10; ++digit) {
      final int next = carry + digit * (10 * (d - 2) - 9 * i);
      if (i == d - 1) {
        if (next == 0 && digit != 0) {
          values.add(Z.valueOf(n + digit * place));
        }
      } else if (next % 10 == 0) {
        search(values, d, i + 1, next / 10, place * 10, n + digit * place);
      }
    }
  }

  /** Construct the sequence. */
  public A131639() {
    super(1, FINITE, new Z[0]);
    // For d > 11 all coefficients are strictly positive.
    final TreeSet<Z> values = new TreeSet<>();
    for (int d = 2; d <= 11; ++d) {
      for (int units = 0; units < 10; ++units) {
        search(values, d, 1, (d - 2) * units, 10, units);
      }
    }
    for (final Z n : values) {
      add(n);
    }
  }
}
