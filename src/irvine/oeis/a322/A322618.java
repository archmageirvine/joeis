package irvine.oeis.a322;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A322618 G.f.: Sum_{n&gt;=0} x^n * (1 + x^n)^n / (1 + x + x^(n+1))^(n+1).
 * @author Sean A. Irvine
 */
public class A322618 extends GfSequence {

  /** Construct the sequence. */
  public A322618() {
    super(0, Series.createSum("x^k * (1 + x^k)^k / (1 + x + x^(k+1))^(k+1)", 0));
  }
}
