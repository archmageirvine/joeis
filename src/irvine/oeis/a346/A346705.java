package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346705 The a(n)-th composition in standard order is the even bisection of the n-th composition in standard order.
 * order.
 * @author Gregory Morse
 */
public class A346705 extends LambdaSequence {

  /** Construct the sequence. */
  public A346705() {
    super(0, n -> PartitionBisection.composition(Z.valueOf(n), false));
  }
}
