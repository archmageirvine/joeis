package irvine.oeis.a179;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.NonlinearExponentialSequence;

/**
 * A179322 G.f.: A(x) = x*exp( Sum_{n&gt;=1} A(A(x^n))/n ).
 * @author Gregory Morse
 */
public class A179322 extends NonlinearExponentialSequence {

  /** Construct the sequence. */
  public A179322() {
    super(1, (k, b) -> SZ.substitute(composition(b), k));
  }

  /**
   * Return G(G(x))/x when G(x) = x*B(x).
   * @param b the unit series B
   * @return the normalized composition
   */
  protected static Series<Z> composition(final Series<Z> b) {
    return SZ.multiply(b, compose(b, b));
  }
}
