package irvine.oeis.a180;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A180166 Row sums of triangle A180165.
 * @author Sean A. Irvine
 */
public class A180166 extends GfSequence {

  /** Construct the sequence. */
  public A180166() {
    super(1, Series.createSum("x^k*(1 + x)/(1 - k*x - k*x^2)", 1));
  }
}

