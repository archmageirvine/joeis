package irvine.oeis.a100;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A100989 Number of partitions of n into parts free of odd hexagonal numbers and the only number with multiplicity in the unrestricted partitions is the number 2 with multiplicity of the form 3k+l, where k is a positive integer and l=0,1.
 * @author Sean A. Irvine
 */
public class A100989 extends GfSequence {

  /** Construct the sequence. */
  public A100989() {
    super(0, Series.createProduct("(1+x^k)/(1-(-1)^k*x^(2*k^2-k))", 1));
  }
}
