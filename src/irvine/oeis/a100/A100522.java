package irvine.oeis.a100;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A100522 Number of partitions of n into parts free of both odd squares and even numbers which are not squares, the odd parts they occur with a single multiplicity, there is no restriction on the even parts.
 * @author Sean A. Irvine
 */
public class A100522 extends GfSequence {

  /** Construct the sequence. */
  public A100522() {
    super(0, Series.createProduct("(1+x^(2*k-1))/(1-(-1)^k*x^(k^2))", 1));
  }
}
