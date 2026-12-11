package irvine.oeis.a357;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.partition.PrimeIndexOrder.Alternating;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A357630 Skew-alternating sum of the prime indices of n.
 * @author Gregory Morse
 */
public class A357630 extends LambdaSequence {

  /** Construct the sequence. */
  public A357630() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.alternating(Alternating.SKEW);
    });
  }
}
