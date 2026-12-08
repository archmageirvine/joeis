package irvine.oeis.a320;

import irvine.oeis.JacobiThetaProductSequence;
import irvine.oeis.LambdaSequence;

/**
 * A320305 a(n) = [q^n] Product_{d | n} theta_3(q^d), where theta_3() is the Jacobi theta function.
 * @author Gregory Morse
 */
public class A320305 extends LambdaSequence {

  /** Construct the sequence. */
  public A320305() {
    super(0, n -> JacobiThetaProductSequence.divisorProduct(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
