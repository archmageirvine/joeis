package irvine.oeis.a399;

import irvine.oeis.JacobiThetaProductSequence;

/**
 * A399343 Expansion of Product_{k&gt;=1} (theta_3(q^k)/theta_4(q^k))^k, where theta_3() and theta_4() are the Jacobi theta functions.
 * Jacobi theta functions.
 * @author Gregory Morse
 */
public class A399343 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A399343() {
    super(k -> k, k -> -k, 1);
  }
}
