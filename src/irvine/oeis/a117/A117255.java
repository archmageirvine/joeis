package irvine.oeis.a117;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A117255 Column 0 of triangle A117254.
 * @author Gregory Morse
 */
public class A117255 extends LambdaSequence {

  /** Construct the sequence. */
  public A117255() {
    super(0, n -> ScaledToeplitzTriangle.element(Math.toIntExact(n), 0, 4, 4));
  }
}
