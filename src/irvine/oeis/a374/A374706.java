package irvine.oeis.a374;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A374706 Sum of minima of the maximal strictly increasing runs in the weakly increasing prime indices of n.
 * @author Gregory Morse
 */
public class A374706 extends LambdaSequence {

  /** Construct the sequence. */
  public A374706() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.increasingRunMinima();
    });
  }
}
