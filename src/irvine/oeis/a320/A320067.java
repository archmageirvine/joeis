package irvine.oeis.a320;

import irvine.oeis.JacobiThetaProductSequence;

/**
 * A320067 Expansion of Product_{k&gt;0} theta_3(q^k), where theta_3() is the Jacobi theta function.
 * @author Gregory Morse
 */
public class A320067 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A320067() {
    super(k -> 1, k -> 0, 1);
  }
}
