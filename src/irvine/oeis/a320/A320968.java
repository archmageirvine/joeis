package irvine.oeis.a320;

import irvine.oeis.JacobiThetaProductSequence;

/**
 * A320968 Expansion of (Product_{k&gt;0} theta_3(q^k)/theta_4(q^k))^(1/2), where theta_3() and theta_4() are the Jacobi theta functions.
 * Jacobi theta functions.
 * @author Gregory Morse
 */
public class A320968 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A320968() {
    super(k -> 1, k -> -1, 2);
  }
}
