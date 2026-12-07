package irvine.oeis.a179;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A179944 Row sums of triangle A179943.
 * @author Sean A. Irvine
 */
public class A179944 extends GfSequence {

  /** Construct the sequence. */
  public A179944() {
    super(0, Series.createSum("x^k/(1 - (k+2)*x + x^2)", 0));
  }
}

