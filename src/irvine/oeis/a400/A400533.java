package irvine.oeis.a400;

import irvine.oeis.JacobiThetaProductSequence;

/**
 * A400533 Expansion of Product_{k&gt;=1} theta_3(q^k)^k, where theta_3() is the Jacobi theta function.
 * @author Gregory Morse
 */
public class A400533 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A400533() {
    super(k -> k, k -> 0, 1);
  }
}
