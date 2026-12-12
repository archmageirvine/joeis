package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325634 a(n) = A091255(n, sigma(n)).
 * @author Gregory Morse
 */
public class A325634 extends LambdaSequence {

  /** Construct the sequence. */
  public A325634() {
    super(1, n -> BinaryPolynomial.gcd(Z.valueOf(n), Functions.SIGMA1.z(n)));
  }
}
