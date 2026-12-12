package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A326285 G.f.: Sum_{n&gt;=0} (n+1) * x^n * (1 + x^n)^n / (1 + x^(n+1))^(n+2).
 * @author Sean A. Irvine
 */
public class A326285 extends GfSequence {

  /** Construct the sequence. */
  public A326285() {
    super(0, Series.createSum("(k+1) * x^k * (1 + x^k)^k / (1 + x^(k+1))^(k+2)", 0));
  }
}
