package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a325.A325567;

/**
 * A379127
 * @author Gregory Morse
 */
public class A379127 extends LambdaSequence {

  /** Construct the sequence. */
  public A379127() {
    super(1, n -> A325567.largestProper(Z.valueOf(n).multiply2().subtract(1)));
  }
}
