package irvine.oeis.a102;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A102291 Total number of prime parts in all compositions of n.
 * @author Sean A. Irvine
 */
public class A102291 extends GfSequence {

  /** Construct the sequence. */
  public A102291() {
    super(0, Series.createSum("x^prime(k)*(1-x)^2/(1-2*x)^2", 1));
  }
}
