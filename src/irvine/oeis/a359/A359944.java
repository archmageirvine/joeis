package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A359944 Number of divisors d of n such that d-1 is a cube.
 * @author Sean A. Irvine
 */
public class A359944 extends GfSequence {

  /** Construct the sequence. */
  public A359944() {
    super(1, Series.createSum("x^(k^3+1)/(1 - x^(k^3+1))", 0, Functions.CBRT::l));
  }
}
