package irvine.oeis.a256;

import irvine.math.ArithmeticDerivativeOrbit;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A256750 Start with n, and repeatedly apply the arithmetic derivative A003415. |a(n)| = the number of iterations to reach 0 (then a(n) is taken nonnegative) or a number having a factor of the form p^p with prime p, in which case a(n) = -|a(n)|.
 * @author Gregory Morse
 */
public class A256750 extends LambdaSequence {

  /** Construct the sequence. */
  public A256750() {
    super(0, n -> Z.valueOf(new ArithmeticDerivativeOrbit(Z.valueOf(n)).signedSteps()));
  }
}
