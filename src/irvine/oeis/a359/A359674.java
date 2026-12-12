package irvine.oeis.a359;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A359674 Zero-based weighted sum of the prime indices of n in weakly increasing order.
 * @author Gregory Morse
 */
public class A359674 extends LambdaSequence {

  /** Construct the sequence. */
  public A359674() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.positionWeighted(false);
    });
  }
}
