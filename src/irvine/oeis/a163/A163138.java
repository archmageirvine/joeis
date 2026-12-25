package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.gf.NonlinearExponentialSequence;

/**
 * A163138 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} (2^n + A(x))^n * x^n/n ).
 * @author Gregory Morse
 */
public class A163138 extends NonlinearExponentialSequence {

  /** Construct the sequence. */
  public A163138() {
    super(0, (k, b) -> SZ.pow(SZ.add(SZ.monomial(Z.valueOf(2).pow(k), 0), b), k));
  }
}
