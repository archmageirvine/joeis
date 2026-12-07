package irvine.oeis.a097;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A097939 Sum of the smallest parts of all compositions of n.
 * @author Sean A. Irvine
 */
public class A097939 extends GfSequence {

  /** Construct the sequence. */
  public A097939() {
    super(1, Series.createSum("x^k/(1-x-x^k)", 0));
  }
}
