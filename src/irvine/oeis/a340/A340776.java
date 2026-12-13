package irvine.oeis.a340;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A340776 G.f.: Sum_{n&gt;=0} x^n/(1 - x*(1+x)^(n+1)).
 * @author Sean A. Irvine
 */
public class A340776 extends GfSequence {

  /** Construct the sequence. */
  public A340776() {
    super(0, Series.createSum("x^k / (1 - x*(1+x)^(k+1))", 0));
  }
}
