package irvine.oeis.a361;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a267.A267124;

/**
 * A361301 For the odd number 2n + 1, the least primitive practical number r such that 2n + 1 = r + p where p is prime.
 * @author Gregory Morse
 */
public class A361301 extends LambdaSequence {

  /** Construct the sequence. */
  public A361301() {
    super(1, n -> {
      final long t = 2 * n + 1;
      for (long k = 1; k <= t - 2; ++k) {
        final Z v = Z.valueOf(k);
        if (Predicates.PRACTICAL.is(v) && A267124.isPrimitivePractical(v) && Z.valueOf(t - k).isProbablePrime()) {
          return v;
        }
      }
      return Z.ZERO;
    });
  }
}
