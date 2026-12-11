package irvine.oeis.a344;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.partition.PrimeIndexOrder.Alternating;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A344617 Sign of the alternating sum of the prime indices of n.
 * @author Gregory Morse
 */
public class A344617 extends LambdaSequence {

  /** Construct the sequence. */
  public A344617() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return Z.valueOf(p.alternating(Alternating.STANDARD).signum());
    });
  }
}
