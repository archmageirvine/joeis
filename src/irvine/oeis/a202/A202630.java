package irvine.oeis.a202;

import irvine.math.z.Z;
import irvine.oeis.gf.NonlinearExponentialSequence;

/**
 * A202630 G.f.: exp( Sum_{n&gt;=1} (3^n + A(x))^n * x^n/n ).
 * @author Gregory Morse
 */
public class A202630 extends NonlinearExponentialSequence {

  /** Construct the sequence. */
  public A202630() {
    super(0, (k, b) -> SZ.pow(SZ.add(SZ.monomial(Z.valueOf(3).pow(k), 0), b), k));
  }
}
