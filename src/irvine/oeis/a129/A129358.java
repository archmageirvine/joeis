package irvine.oeis.a129;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A129358 G.f.: A(x) = Product_{n&gt;=1} [ (1-x)^5*(1 + 5x + 15x^2 +...+ n(n+1)(n+2)(n+3)/4!*x^(n-1)) ].
 * @author Sean A. Irvine
 */
public class A129358 extends GfSequence {

  /** Construct the sequence. */
  public A129358() {
    super(0, Series.createProduct("1 - (k+1)*(k+2)*(k+3)*(k+4)/24*x^k + 4*k*(k+2)*(k+3)*(k+4)/24*x^(k+1) - 6*k*(k+1)*(k+3)*(k+4)/24*x^(k+2) + 4*k*(k+1)*(k+2)*(k+4)/24*x^(k+3) - k*(k+1)*(k+2)*(k+3)/24*x^(k+4)", 1));
  }
}
