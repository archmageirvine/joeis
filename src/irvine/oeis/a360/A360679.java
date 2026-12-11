package irvine.oeis.a360;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A360679 Sum of the right half (inclusive) of the prime indices of n.
 * @author Gregory Morse
 */
public class A360679 extends LambdaSequence {

  /** Construct the sequence. */
  public A360679() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.half(true, true);
    });
  }
}
