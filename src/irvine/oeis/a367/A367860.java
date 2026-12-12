package irvine.oeis.a367;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367860 Sum of the multiset multiplicity cokernel (in which each multiplicity becomes the greatest element of that multiplicity) of the prime indices of n.
 * @author Gregory Morse
 */
public class A367860 extends LambdaSequence {

  /** Construct the sequence. */
  public A367860() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.multiplicityExtremum(true);
    });
  }
}
