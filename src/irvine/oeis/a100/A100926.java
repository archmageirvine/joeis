package irvine.oeis.a100;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A100926 Number of partitions of n into parts free of odd squares and the only number with multiplicity in the unrestricted partitions is the number 2.
 * @author Sean A. Irvine
 */
public class A100926 extends GfSequence {

  /** Construct the sequence. */
  public A100926() {
    super(0, Series.createProduct("(1+x^k)/(1-(-1)^k*x^(k^2))", 1));
  }
}
