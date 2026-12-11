package irvine.oeis.a360;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A360677 Sum of the right half (exclusive) of the prime indices of n.
 * @author Gregory Morse
 */
public class A360677 extends LambdaSequence {

  /** Construct the sequence. */
  public A360677() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.half(true, false);
    });
  }
}
