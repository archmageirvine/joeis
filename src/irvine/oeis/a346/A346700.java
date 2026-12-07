package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346700 Sum of the even bisection (even-indexed parts) of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A346700 extends LambdaSequence {

  /** Construct the sequence. */
  public A346700() {
    super(1, n -> PartitionBisection.sum(Z.valueOf(n), false, true));
  }
}
