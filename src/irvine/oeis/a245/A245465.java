package irvine.oeis.a245;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A244618
 * @author Sean A. Irvine
 */
public class A245465 extends GfSequence {

  /** Construct the sequence. */
  public A245465() {
    super(0, Series.createSum("x^k * (1-x)^k / ((1-x)^(k+1) + x)^(k+1)", 0));
  }
}

