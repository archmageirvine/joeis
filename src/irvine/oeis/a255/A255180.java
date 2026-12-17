package irvine.oeis.a255;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A255180 Number of partitions of n in which two summands (of each size) are designated.
 * @author Sean A. Irvine
 */
public class A255180 extends GfSequence {

  /** Construct the sequence. */
  public A255180() {
    super(0, Series.createProduct("1 + x^(2*k)/(1 - x^k)^3", 1));
  }
}
