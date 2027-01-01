package irvine.oeis.a283;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A283183 Number of partitions of n into a prime and a square of an arbitrary integer.
 * @author Gregory Morse
 */
public class A283183 extends LambdaSequence {

  /** Construct the sequence. */
  public A283183() {
    super(1, n -> {
      long count = Predicates.PRIME.is(n) ? 1 : 0;
      for (long k = 1; k * k < n; ++k) {
        if (Predicates.PRIME.is(n - k * k)) {
          count += 2;
        }
      }
      return Z.valueOf(count);
    });
  }
}
