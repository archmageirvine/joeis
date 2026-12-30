package irvine.oeis.a107;

import irvine.math.predicate.Predicates;
import irvine.math.z.PellConvergents;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A107997 Squarefree integers m congruent to 5 modulo 8 such that the minimal solution of the Pell equation x^2 - m*y^2 = +-4 has both x and y odd.
 * @author Gregory Morse
 */
public class A107997 extends FilterSequence {

  /** Construct the sequence. */
  public A107997() {
    super(1, new A000027(), m -> {
      if (m.mod(8) != 5 || !Predicates.SQUARE_FREE.is(m)) {
        return false;
      }
      // An odd solution is primitive and conversely. For m > 16
      // its ratio is a convergent; for m = 5 or 13 take y = 1.
      final long d = m.longValueExact();
      return d < 16 || PellConvergents.hasNorm(d, 4) || PellConvergents.hasNorm(d, -4);
    });
  }
}
