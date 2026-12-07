package irvine.oeis.a244;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A244616 G.f.: Sum_{n&gt;=0} (3 + x^n)^n * x^n / (1-x)^(n+1).
 * @author Sean A. Irvine
 */
public class A244616 extends GfSequence {

  /** Construct the sequence. */
  public A244616() {
    super(0, Series.createSum("x^(k*(k+1)) / (1-x - 3*x^(k+1))^(k+1)", 0));
  }
}

