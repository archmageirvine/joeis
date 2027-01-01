package irvine.oeis.a323;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323169 Greatest common divisor of the set of solutions to phi(x) = n, or 0 if n is not a totient.
 * @author Gregory Morse
 */
public class A323169 extends LambdaSequence {

  /** Construct the sequence. */
  public A323169() {
    super(1, n -> InverseEuler.inversePhi(n).stream().reduce(Z.ZERO, Z::gcd));
  }
}
