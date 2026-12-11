package irvine.oeis.a353;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A353862 Greatest run-sum of the prime indices of n.
 * @author Gregory Morse
 */
public class A353862 extends LambdaSequence {

  /** Construct the sequence. */
  public A353862() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.runExtremum(true);
    });
  }
}
