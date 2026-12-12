package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A326269 G.f.: Sum_{n&gt;=0} (1+x + x^n)^n * x^n.
 * @author Sean A. Irvine
 */
public class A326269 extends GfSequence {

  /** Construct the sequence. */
  public A326269() {
    super(0, Series.createSum("x^(k*(k+1)) / (1 - x^(k+1) - x^(k+2))^(k+1)", 0));
  }
}
