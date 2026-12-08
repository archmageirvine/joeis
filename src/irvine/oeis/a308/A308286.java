package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.oeis.JacobiThetaProductSequence;

/**
 * A308286 Expansion of Product_{i&gt;=1, j&gt;=1} theta_3(x^(i*j)), where theta_3() is the Jacobi theta function.
 * @author Gregory Morse
 */
public class A308286 extends JacobiThetaProductSequence {

  /** Construct the sequence. */
  public A308286() {
    super(Functions.SIGMA0::l, k -> 0, 1);
  }
}
