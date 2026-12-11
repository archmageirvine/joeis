package irvine.oeis.a360;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A360676 Sum of the left half (exclusive) of the prime indices of n.
 * @author Gregory Morse
 */
public class A360676 extends LambdaSequence {

  /** Construct the sequence. */
  public A360676() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.half(false, false);
    });
  }
}
