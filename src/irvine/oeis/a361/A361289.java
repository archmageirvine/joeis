package irvine.oeis.a361;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A361289 For the odd numbers 2n + 1, the least practical number r such that 2n + 1 = r + p where p is prime.
 * @author Gregory Morse
 */
public class A361289 extends LambdaSequence {

  /** Construct the sequence. */
  public A361289() {
    super(1, n -> {
      final long t = 2 * n + 1;
      for (long k = 1; k <= t - 2; ++k) {
        if (Predicates.PRACTICAL.is(k) && Z.valueOf(t - k).isProbablePrime()) {
          return Z.valueOf(k);
        }
      }
      return Z.ZERO;
    });
  }
}
