package irvine.oeis.a244;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A244615 G.f.: Sum_{n&gt;=0} (2 + x^n)^n * x^n / (1-x)^(n+1).
 * @author Sean A. Irvine
 */
public class A244615 extends GfSequence {

  /** Construct the sequence. */
  public A244615() {
    super(0, Series.createSum("x^(k*(k+1)) / (1-x - 2*x^(k+1))^(k+1)", 0));
  }
}

