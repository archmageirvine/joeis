package irvine.oeis.a245;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A245465 G.f.: Sum_{n&gt;=0} x^n * Sum_{k=0..n} C(n,k) * (1/(1-x)^k - 1)^k.
 * @author Sean A. Irvine
 */
public class A245465 extends GfSequence {

  /** Construct the sequence. */
  public A245465() {
    super(0, Series.createSum("x^k * (1-x)^k / ((1-x)^(k+1) + x)^(k+1)", 0));
  }
}

