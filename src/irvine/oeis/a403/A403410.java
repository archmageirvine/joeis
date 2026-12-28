package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A403410 allocated for Richard R. Forberg.
 * @author Sean A. Irvine
 */
public class A403410 extends FilterNumberSequence {

  // After Andrew Howroyd

  /** Construct the sequence. */
  public A403410() {
    super(1, k -> {
      final Z m = Z.valueOf(k).pow(3);
      final long end = m.divide(3).sqrt().longValueExact();
      for (long p = 2; p <= end; p = Functions.NEXT_PRIME.l(p)) {
        if (Predicates.SUM_OF_2_SQUARES.is(m.subtract(p * p))) {
          final Z mp = m.subtract(p * p);
          final long endq = mp.divide2().sqrt().longValueExact();
          for (long q = p; q <= endq; q = Functions.NEXT_PRIME.l(q)) {
            final Z[] sr = mp.subtract(q * q).sqrtAndRemainder();
            if (sr[1].isZero() && sr[0].isProbablePrime()) {
              return true;
            }
          }
        }
      }
      return false;
    });
  }
}
