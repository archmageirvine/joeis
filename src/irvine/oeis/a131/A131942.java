package irvine.oeis.a131;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A131942 Number of partitions of n in which each odd part has odd multiplicity.
 * @author Sean A. Irvine
 */
public class A131942 extends GfSequence {

  /** Construct the sequence. */
  public A131942() {
    super(0, Series.createProduct("(1+x^(2*k-1)-x^(4*k-2))/((1-x^(2*k))*(1-x^(4*k-2)))", 1));
  }
}
