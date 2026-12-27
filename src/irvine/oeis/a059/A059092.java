package irvine.oeis.a059;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A059092 Zeroless pandigitals expressible as a product of five factors that concatenate to another zeroless pandigital.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A059092 extends FiniteSequence {

  private static void search(final TreeSet<Long> solutions, final int[] digits, final int start, final int left, final int min, final long product) {
    int t = 0;
    for (int k = start; k <= digits.length - left; ++k) {
      t = 10 * t + digits[k];
      if (t >= min) {
        if (left > 1) {
          search(solutions, digits, k + 1, left - 1, t, product * t);
        } else if (k == digits.length - 1) {
          final long n = product * t;
          if (n >= 100000000 && Functions.SYNDROME.i(n) == 1022) {
            solutions.add(n);
          }
        }
      }
    }
  }

  /** Construct the sequence. */
  public A059092() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Long> solutions = new TreeSet<>();
    final Permutation perm = new Permutation(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9});
    int[] p;
    while ((p = perm.next()) != null) {
      search(solutions, p, 0, 5, 1, 1);
    }
    for (final long n : solutions) {
      add(Z.valueOf(n));
    }
  }
}
