package irvine.oeis.a202;

import irvine.math.z.Z;
import irvine.oeis.gf.NonlinearExponentialSequence;

/**
 * A202518 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} (2^n - A(x))^n * x^n/n ).
 * @author Gregory Morse
 */
public class A202518 extends NonlinearExponentialSequence {

  /** Construct the sequence. */
  public A202518() {
    super(0, (k, b) -> SZ.pow(SZ.add(SZ.monomial(Z.valueOf(2).pow(k), 0), SZ.negate(b)), k));
  }
}
