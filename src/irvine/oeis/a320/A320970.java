package irvine.oeis.a320;

import irvine.oeis.JacobiThetaProductSequence;

/**
 * A320970 Expansion of Product_{k&gt;0} theta_4(q^k)/theta_3(q^k), where theta_3() and theta_4() are the Jacobi theta functions.
 * theta functions.
 * @author Gregory Morse
 */
public class A320970 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A320970() {
    super(k -> -1, k -> 1, 1);
  }
}
