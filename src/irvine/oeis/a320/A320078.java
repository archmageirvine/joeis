package irvine.oeis.a320;

import irvine.oeis.JacobiThetaProductSequence;

/**
 * A320078 Expansion of Product_{k&gt;0} theta_3(q^(2*k-1)), where theta_3() is the Jacobi theta function.
 * @author Gregory Morse
 */
public class A320078 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A320078() {
    super(k -> k & 1, k -> 0, 1);
  }
}
