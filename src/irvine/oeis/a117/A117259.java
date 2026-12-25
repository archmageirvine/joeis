package irvine.oeis.a117;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A117259 Column 0 of triangle A117258.
 * @author Gregory Morse
 */
public class A117259 extends LambdaSequence {

  /** Construct the sequence. */
  public A117259() {
    super(0, n -> ScaledToeplitzTriangle.element(Math.toIntExact(n), 0, 2, 4));
  }
}
