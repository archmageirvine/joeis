package irvine.oeis.a347;

import irvine.oeis.a047.A047920;
import irvine.oeis.triangle.TriangleAntidiagonalSumSequence;

/**
 * A347431 Antidiagonal sums of A047920.
 * @author Gregory Morse
 */
public class A347431 extends TriangleAntidiagonalSumSequence {

  /** Construct the sequence. */
  public A347431() {
    super(0, new A047920());
  }
}
