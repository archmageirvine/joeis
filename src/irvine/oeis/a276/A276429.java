package irvine.oeis.a276;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A276429 Number of partitions of n containing no part i of multiplicity i.
 * @author Sean A. Irvine
 */
public class A276429 extends GfSequence {

  /** Construct the sequence. */
  public A276429() {
    super(0, Series.createProduct("1/(1-x^k) - x^(k^2)", 1));
  }
}
