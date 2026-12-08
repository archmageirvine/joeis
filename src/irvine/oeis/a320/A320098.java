package irvine.oeis.a320;

import irvine.oeis.JacobiThetaProductSequence;

/**
 * A320098 Expansion of Product_{k&gt;0} 1/theta_3(q^(2*k-1)), where theta_3() is the Jacobi theta function.
 * @author Gregory Morse
 */
public class A320098 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A320098() {
    super(k -> -(k & 1), k -> 0, 1);
  }
}
