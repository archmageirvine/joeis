package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A326607 G.f.: Sum_{n&gt;=0} (2*n+1) * x^n * (1 - x^n)^n.
 * @author Sean A. Irvine
 */
public class A326607 extends GfSequence {

  /** Construct the sequence. */
  public A326607() {
    super(0, Series.createSum("(-1)^k * (2*k+1 + x^(k+1)) * x^(k*(k+1)) / (1 - x^(k+1))^(k+2)", 0));
  }
}
