package irvine.oeis.a277;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A277099 Number of partitions of n containing no part i of multiplicity i+1.
 * @author Sean A. Irvine
 */
public class A277099 extends GfSequence {

  /** Construct the sequence. */
  public A277099() {
    super(0, Series.createProduct("1/(1-x^k) - x^(k*(k+1))", 1));
  }
}
