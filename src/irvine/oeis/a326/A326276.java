package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A326276 G.f.: Sum_{n&gt;=0} (1 + (1+x)^(n+1))^n * x^n.
 * @author Sean A. Irvine
 */
public class A326276 extends GfSequence {

  /** Construct the sequence. */
  public A326276() {
    super(0, Series.createSum("(1+x)^(k*(k+1)) * x^k / (1 - x*(1+x)^k)^(k+1)", 0));
  }
}
