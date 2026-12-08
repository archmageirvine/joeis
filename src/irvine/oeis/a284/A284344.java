package irvine.oeis.a284;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A284344 Sum of the divisors of n that are not divisible by 10.
 * @author Sean A. Irvine
 */
public class A284344 extends GfSequence {

  /** Construct the sequence. */
  public A284344() {
    super(1, Series.createSum("k*x^k/(1 - x^k) - (10*k)*x^(10*k)/(1 - x^(10*k))", 1));
  }
}

