package irvine.oeis.a102;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A102247 Number of partitions of n in which each odd part has odd multiplicity and each even part has even multiplicity.
 * @author Sean A. Irvine
 */
public class A102247 extends GfSequence {

  /** Construct the sequence. */
  public A102247() {
    super(0, Series.createProduct("(1+x^(2*k-1)-x^(4*k-2))/(1-x^(2*k))", 1));
  }
}
