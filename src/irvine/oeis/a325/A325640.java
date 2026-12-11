package irvine.oeis.a325;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.a000.A000027;
import irvine.oeis.a009.A009194;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A325640 a(n) = A091255(n, A009194(n)) = A091255(n, gcd(n, sigma(n))).
 * @author Gregory Morse
 */
public class A325640 extends PairTransformSequence {

  /** Construct the sequence. */
  public A325640() {
    super(1, new A000027(), new A009194(), (k, u, v) -> BinaryPolynomial.gcd(u, v));
  }
}
