package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346697 Sum of the odd-indexed parts (odd bisection) of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A346697 extends LambdaSequence {

  /** Construct the sequence. */
  public A346697() {
    super(1, n -> PartitionBisection.sum(Z.valueOf(n), true, false));
  }
}
