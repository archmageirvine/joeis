package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346698 Sum of the even-indexed parts (even bisection) of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A346698 extends LambdaSequence {

  /** Construct the sequence. */
  public A346698() {
    super(1, n -> PartitionBisection.sum(Z.valueOf(n), false, false));
  }
}
