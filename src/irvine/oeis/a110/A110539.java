package irvine.oeis.a110;

import irvine.oeis.triangle.TriangleAntidiagonalSumSequence;

/**
 * A110539 Diagonal sums of A110537 viewed as a number triangle.
 * @author Gregory Morse
 */
public class A110539 extends TriangleAntidiagonalSumSequence {

  /** Construct the sequence. */
  public A110539() {
    super(1, new A110537());
  }
}
