package irvine.oeis.a329;

import java.util.TreeSet;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A329182 Negative discriminants with form class group isomorphic to C_2 X C_2 (negated).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A329182 extends FiniteSequence {

  /** Construct the sequence. */
  public A329182() {
    super(1, FINITE, new int[0]);
    final TreeSet<Long> terms = new TreeSet<>();
    // The field class number divides 4, so Watkins' bound for h <= 10 suffices.
    for (long d = 1; d <= 13843; ++d) {
      final long disc = (d & 3) == 3 ? d : 4 * d;
      if (disc <= 13843 && Functions.MOBIUS.i(d) != 0 && 4 % LongUtils.classNumber(-disc) == 0) {
        // The order class number formula gives phi(f) <= 3h = 12
        // (unit index at most 3), and f <= 2 phi(f)^2.
        for (long f = 1; f <= 288; ++f) {
          if (Functions.PHI.l(f) <= 12) {
            final long n = disc * f * f;
            if (rank(n) == 2 && LongUtils.classNumber(-n) == 4) {
              terms.add(n);
            }
          }
        }
      }
    }
    for (final long n : terms) {
      add(Z.valueOf(n));
    }
  }

  // Genus theory for the discriminant -n, including nonmaximal orders.
  private static int rank(final long n) {
    final int t = Functions.OMEGA.i(n >> Long.numberOfTrailingZeros(n));
    if ((n & 1) != 0 || (n & 15) == 12) {
      return t - 1;
    }
    return (n & 31) == 0 ? t + 1 : t;
  }
}
