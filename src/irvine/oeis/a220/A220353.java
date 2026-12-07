package irvine.oeis.a220;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A220353 G.f.: Sum_{n&gt;=0} (1 - (1-x)^n)^n.
 * @author Sean A. Irvine
 */
public class A220353 extends GfSequence {

  /** Construct the sequence. */
  public A220353() {
    super(0, Series.createSum("(1 - (1-x)^k)^k", 0));
  }
}

