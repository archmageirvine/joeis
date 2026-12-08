package irvine.oeis.a260;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A260180 G.f.: Sum_{n&gt;=0} x^n * (1 - x^n)^n.
 * @author Sean A. Irvine
 */
public class A260180 extends GfSequence {

  /** Construct the sequence. */
  public A260180() {
    super(0, Series.createSum("x^k * (1 - x^k)^k", 0));
  }
}

