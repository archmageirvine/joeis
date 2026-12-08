package irvine.oeis.a280;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A280375 Expansion of Sum_{k&gt;=1} k^3*x^(k^2)/(1 - x^k).
 * @author Sean A. Irvine
 */
public class A280375 extends GfSequence {

  /** Construct the sequence. */
  public A280375() {
    super(1, Series.createSum("(k^3)*x^(k^2)/(1 - x^k)", 1));
  }
}

