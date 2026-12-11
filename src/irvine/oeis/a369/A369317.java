package irvine.oeis.a369;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A369317 a(n) = A091255(n, n + 1).
 * @author Gregory Morse
 */
public class A369317 extends LambdaSequence {

  /** Construct the sequence. */
  public A369317() {
    super(1, n -> BinaryPolynomial.gcd(Z.valueOf(n), Z.valueOf(n).add(1)));
  }
}
