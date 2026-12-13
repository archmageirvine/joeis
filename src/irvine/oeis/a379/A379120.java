package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a325.A325567;

/**
 * A379120
 * @author Gregory Morse
 */
public class A379120 extends LambdaSequence {

  private static Z quotient(final Z n) {
    return n.divide(A325567.largestProper(n));
  }

  /** Construct the sequence. */
  public A379120() {
    super(1, n -> quotient(Z.valueOf(n)));
  }
}
