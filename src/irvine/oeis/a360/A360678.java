package irvine.oeis.a360;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A360678 Sum of the left half (inclusive) of the prime indices of n.
 * @author Gregory Morse
 */
public class A360678 extends LambdaSequence {

  /** Construct the sequence. */
  public A360678() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.half(false, true);
    });
  }
}
