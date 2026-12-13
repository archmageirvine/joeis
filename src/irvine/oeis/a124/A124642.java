package irvine.oeis.a124;

import irvine.oeis.a096.A096465;
import irvine.oeis.triangle.TriangleAntidiagonalSumSequence;

/**
 * A124642 Antidiagonal sums of A096465.
 * @author Gregory Morse
 */
public class A124642 extends TriangleAntidiagonalSumSequence {

  /** Construct the sequence. */
  public A124642() {
    super(0, new A096465());
  }
}
