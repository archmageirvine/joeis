package irvine.oeis.a119;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A119971 G.f. Sum_{k&gt;=0} (x^2/(1-x)^3)^(2^k-1).
 * @author Sean A. Irvine
 */
public class A119971 extends GfSequence {

  /** Construct the sequence. */
  public A119971() {
    super(0, Series.createSum("(x^2/(1-x)^3)^(2^k-1)", 0));
  }
}

