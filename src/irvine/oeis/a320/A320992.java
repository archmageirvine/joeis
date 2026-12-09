package irvine.oeis.a320;

import irvine.oeis.JacobiThetaProductSequence;

/**
 * A320992 Expansion of (Product_{k&gt;0} theta_4(q^k)/theta_3(q^k))^(1/2), where theta_3() and theta_4() are the Jacobi theta functions.
 * Jacobi theta functions.
 * @author Gregory Morse
 */
public class A320992 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A320992() {
    super(k -> -1, k -> 1, 2);
  }
}
