package irvine.oeis.a320;

import irvine.oeis.JacobiThetaProductSequence;

/**
 * A320967 Expansion of Product_{k&gt;0} theta_3(q^k)/theta_4(q^k), where theta_3() and theta_4() are the Jacobi theta functions.
 * theta functions.
 * @author Gregory Morse
 */
public class A320967 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A320967() {
    super(k -> 1, k -> -1, 1);
  }
}
