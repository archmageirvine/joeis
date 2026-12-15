package irvine.oeis.a129;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A129356 G.f.: A(x) = Product_{n&gt;=1} [ (1-x)^3*(1 + 3x + 6x^2 +...+ n(n+1)/2*x^(n-1)) ].
 * @author Sean A. Irvine
 */
public class A129356 extends GfSequence {

  /** Construct the sequence. */
  public A129356() {
    super(0, Series.createProduct("1 - (k+1)*(k+2)/2*x^k + k*(k+2)*x^(k+1) - k*(k+1)/2*x^(k+2)", 1));
  }
}
