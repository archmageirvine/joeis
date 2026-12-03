package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346701 Heinz number of the odd bisection (odd-indexed parts) of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A346701 extends LambdaSequence {

  /** Construct the sequence. */
  public A346701() {
    super(1, n -> PartitionBisection.product(Z.valueOf(n), true, true));
  }
}
