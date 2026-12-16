package irvine.oeis.a227;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A227681 G.f.: exp( Sum_{n&gt;=1} x^n * (1+x)^n / (n*(1-x^n)) ).
 * @author Sean A. Irvine
 */
public class A227681 extends GfSequence {

  /** Construct the sequence. */
  public A227681() {
    super(0, Series.createProduct("1/(1 - (1 + x)*x^k)", 1));
  }
}
