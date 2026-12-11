package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325635 a(n) = A091255(2n, sigma(n)).
 * @author Gregory Morse
 */
public class A325635 extends LambdaSequence {

  /** Construct the sequence. */
  public A325635() {
    super(1, n -> BinaryPolynomial.gcd(Z.valueOf(n).multiply2(), Functions.SIGMA1.z(n)));
  }
}
