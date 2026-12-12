package irvine.oeis.a323;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A323695 G.f.: Sum_{n&gt;=0} x^n * (1 - x^(n+1))^n / (1 + x^(n+1))^(n+1).
 * @author Sean A. Irvine
 */
public class A323695 extends GfSequence {

  /** Construct the sequence. */
  public A323695() {
    super(0, Series.createSum("x^k * (1 - x^(k+1))^(2*k+1) / (1 - x^(2*k+2))^(k+1)", 0));
  }
}
