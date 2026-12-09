package irvine.oeis.a321;

import irvine.oeis.JacobiThetaProductSequence;

/**
 * A321027 Expansion of Product_{k&gt;0} theta_3(q^(2*k))/theta_3(q^(2*k-1)), where theta_3() is the Jacobi theta function.
 * function.
 * @author Gregory Morse
 */
public class A321027 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A321027() {
    super(k -> (k & 1) == 1 ? -1 : 1, k -> 0, 1);
  }
}
