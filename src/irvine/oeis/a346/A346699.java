package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346699 Sum of the odd bisection (odd-indexed parts) of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A346699 extends LambdaSequence {

  /** Construct the sequence. */
  public A346699() {
    super(1, n -> PartitionBisection.sum(Z.valueOf(n), true, true));
  }
}
