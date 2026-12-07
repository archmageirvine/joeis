package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346702 The a(n)-th composition in standard order is the odd bisection of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A346702 extends LambdaSequence {

  /** Construct the sequence. */
  public A346702() {
    super(0, n -> PartitionBisection.composition(Z.valueOf(n), true));
  }
}
