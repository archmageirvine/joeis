package irvine.oeis.a130;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A130126 Number of partitions of n in which each even part has odd multiplicity.
 * @author Sean A. Irvine
 */
public class A130126 extends GfSequence {

  /** Construct the sequence. */
  public A130126() {
    super(0, Series.createProduct("(1+x^(2*k)-x^(4*k))/((1-x^(2*k-1))*(1-x^(4*k)))", 1));
  }
}
