package irvine.oeis.a337;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;

/**
 * A337004 Turn sequence of the R5 dragon curve.
 * @author Sean A. Irvine
 */
public class A337004 extends GfSequence {

  /** Construct the sequence. */
  public A337004() {
    super(1, Series.createSum("(x^(5^k) + x^(2*5^k) - x^(3*5^k) - x^(4*5^k)) / (1 - x^(5^(k+1)))", 0, k -> 1 + Z.valueOf(k).root(5).longValue()));
  }
}
