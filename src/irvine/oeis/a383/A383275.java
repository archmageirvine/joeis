package irvine.oeis.a383;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A383275 Number of compositions of n such that any part 1 can be k different colors where k is the current record having appeared in the composition.
 * @author Sean A. Irvine
 */
public class A383275 extends GfSequence {

  /** Construct the sequence. */
  public A383275() {
    super(0, Series.createProduct("1 + x^k/(1 - k*x - (x^2 - x^(k+1))/(1-x))", 1));
  }
}
