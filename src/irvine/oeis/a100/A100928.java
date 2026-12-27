package irvine.oeis.a100;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A100928 Number of partitions of n into parts free of odd octagonal (star) numbers: k(3k-2) and the only number with multiplicity in the unrestricted partitions is the number 2 with multiplicity of the form :4k+2l, k a positive integer and l=0,1.
 * @author Sean A. Irvine
 */
public class A100928 extends GfSequence {

  /** Construct the sequence. */
  public A100928() {
    super(0, Series.createProduct("(1+x^k)/(1-(-1)^k*x^(3*k^2-2*k))", 1));
  }
}
