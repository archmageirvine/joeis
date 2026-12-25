package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleAntidiagonalSumSequence;

/**
 * A113140 Diagonal sums of a Delannoy related triangle.
 * @author Gregory Morse
 */
public class A113140 extends TriangleAntidiagonalSumSequence {

  /** Construct the sequence. */
  public A113140() {
    super(0, new A113139());
  }
}
