package irvine.oeis.a117;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A117257 Column 0 of triangle A117256.
 * @author Gregory Morse
 */
public class A117257 extends LambdaSequence {

  /** Construct the sequence. */
  public A117257() {
    super(0, n -> ScaledToeplitzTriangle.element(Math.toIntExact(n), 0, 5, 5));
  }
}
