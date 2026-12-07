package irvine.oeis.a220;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A220352 G.f.: Sum_{n&gt;=0} ((1+x)^n - 1)^n / (1+x)^(n^2).
 * @author Sean A. Irvine
 */
public class A220352 extends GfSequence {

  /** Construct the sequence. */
  public A220352() {
    super(0, Series.createSum("((1+x)^k - 1)^k / (1+x)^(k^2)", 0));
  }
}

