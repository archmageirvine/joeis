package irvine.oeis.a340;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A340775 G.f.: Sum_{n&gt;=0} x^n/(1 - x^2*(1+x)^n).
 * @author Sean A. Irvine
 */
public class A340775 extends GfSequence {

  /** Construct the sequence. */
  public A340775() {
    super(0, Series.createSum("x^k / (1 - x^2*(1+x)^k)", 0));
  }
}
