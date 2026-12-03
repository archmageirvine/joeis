package irvine.oeis.a403;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A402070.
 * @author Sean A. Irvine
 */
public class A403084 extends GfSequence {

  /** Construct the sequence. */
  public A403084() {
    super(0, Series.createProduct("(1 - x^(11*k))/((1 - x^(11*k-10))*(1 - x^(11*k-1)))", 1));
  }
}
