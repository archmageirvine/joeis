package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.oeis.JacobiThetaProductSequence;

/**
 * A308288 Expansion of Product_{i&gt;=1, j&gt;=1} theta_3(x^(i*j))/theta_4(x^(i*j)), where theta_() is the Jacobi theta function.
 * theta function.
 * @author Gregory Morse
 */
public class A308288 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A308288() {
    super(Functions.SIGMA0::l, k -> -Functions.SIGMA0.l(k), 1);
  }
}
