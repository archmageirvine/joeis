package irvine.oeis.a367;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367581 Sum of the multiset multiplicity kernel (in which each multiplicity becomes the least element of that multiplicity) of the prime indices of n.
 * @author Gregory Morse
 */
public class A367581 extends LambdaSequence {

  /** Construct the sequence. */
  public A367581() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.multiplicityExtremum(false);
    });
  }
}
