package irvine.oeis.a363;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.partition.PrimeIndexOrder.Alternating;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363620 Reverse-weighted alternating sum of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A363620 extends LambdaSequence {

  /** Construct the sequence. */
  public A363620() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.alternating(Alternating.REVERSE_WEIGHTED);
    });
  }
}
