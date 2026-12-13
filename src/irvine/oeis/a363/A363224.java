package irvine.oeis.a363;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A363224 Number of integer compositions of n in which the least part appears more than once.
 * @author Sean A. Irvine
 */
public class A363224 extends GfSequence {

  /** Construct the sequence. */
  public A363224() {
    super(1, Series.createSum("(x^(2*k) * (x-1)^3)/((x^k + x - 1)*(x^(k+1) + x - 1)^2)", 1, k -> k / 2));
  }
}
