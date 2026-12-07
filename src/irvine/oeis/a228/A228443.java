package irvine.oeis.a228;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A228443 G.f.: Sum_{k&gt;=0} (2*k + 1) * x^k / (1 + x^(2*k + 1)).
 * @author Sean A. Irvine
 */
public class A228443 extends GfSequence {

  /** Construct the sequence. */
  public A228443() {
    super(0, Series.createSum("((-1)^k) * x^k * (1 + x^(2*k + 1)) / (1 - x^(2*k + 1))^2", 0));
  }
}

