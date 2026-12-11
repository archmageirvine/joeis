package irvine.oeis.a363;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.partition.PrimeIndexOrder.Alternating;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363619 Weighted alternating sum of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A363619 extends LambdaSequence {

  /** Construct the sequence. */
  public A363619() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.alternating(Alternating.WEIGHTED);
    });
  }
}
