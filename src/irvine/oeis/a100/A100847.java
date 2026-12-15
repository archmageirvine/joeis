package irvine.oeis.a100;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A100847 Number of partitions of 2n in which each odd part has even multiplicity and each even part has odd multiplicity.
 * @author Sean A. Irvine
 */
public class A100847 extends GfSequence {

  /** Construct the sequence. */
  public A100847() {
    super(0, Series.createProduct("(1+x^k-x^(2*k))/(1-x^k)", 1));
  }
}
