package irvine.oeis.a129;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A129355 G.f.: A(x) = Product_{n&gt;=1} [ (1-x)^2*(1 + 2x + 3x^2 +...+ n*x^(n-1)) ].
 * @author Sean A. Irvine
 */
public class A129355 extends GfSequence {

  /** Construct the sequence. */
  public A129355() {
    super(0, Series.createProduct("1 - (k+1)*x^k + k*x^(k+1)", 1));
  }
}
