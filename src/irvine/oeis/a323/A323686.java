package irvine.oeis.a323;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A323686 G.f.: Sum_{n&gt;=0} x^n * ((1+x)^n + (-1)^n)^n / (1 - (-1)^n*x*(1+x)^n)^(n+1).
 * @author Sean A. Irvine
 */
public class A323686 extends GfSequence {

  /** Construct the sequence. */
  public A323686() {
    super(0, Series.createSum("x^k * ((1+x)^k + (-1)^k)^k / (1 - (-1)^k*x*(1+x)^k)^(k+1)", 0));
  }
}
