package irvine.oeis.a115;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A115584 Number of partitions of n in which each part k occurs more than k times.
 * @author Sean A. Irvine
 */
public class A115584 extends GfSequence {

  /** Construct the sequence. */
  public A115584() {
    super(0, Series.createProduct("(1-x^k+x^(k*(k+1)))/(1-x^k)", 1));
  }
}
