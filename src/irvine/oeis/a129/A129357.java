package irvine.oeis.a129;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A129357 G.f.: A(x) = Product_{n&gt;=1} [ (1-x)^4*(1 + 4x + 10x^2 +...+ n(n+1)(n+2)/3!*x^(n-1)) ].
 * @author Sean A. Irvine
 */
public class A129357 extends GfSequence {

  /** Construct the sequence. */
  public A129357() {
    super(0, Series.createProduct("1 - (k+1)*(k+2)*(k+3)/6*x^k + 3*k*(k+2)*(k+3)/6*x^(k+1) - 3*k*(k+1)*(k+3)/6*x^(k+2) + k*(k+1)*(k+2)/6*x^(k+3)", 1));
  }
}
