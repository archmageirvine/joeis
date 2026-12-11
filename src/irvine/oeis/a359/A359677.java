package irvine.oeis.a359;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A359677 Zero-based weighted sum of the reversed (weakly decreasing) prime indices of n.
 * @author Gregory Morse
 */
public class A359677 extends LambdaSequence {

  /** Construct the sequence. */
  public A359677() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.positionWeighted(true);
    });
  }
}
