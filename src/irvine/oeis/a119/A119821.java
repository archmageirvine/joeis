package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A119821 Coefficients of x^n in the n-th iteration of x/(1-x)^2 for n&gt;=1.
 * @author Gregory Morse
 */
public class A119821 extends LambdaSequence {

  /** Construct the sequence. */
  public A119821() {
    super(1, new IterationTransformTriangle(1, IterationTransformTriangle.Mode.DIAGONAL_SHIFT, k -> Z.valueOf(k + 1)).iterateDiagonal(0));
  }
}
