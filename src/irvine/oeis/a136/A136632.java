package irvine.oeis.a136;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A136632 a(n) = Sum_{k=0..n} A136630(n,k) * 2^(nk).
 * @author Sean A. Irvine
 */
public class A136632 extends EgfSequence {

  /** Construct the sequence. */
  public A136632() {
    super(0, Series.createSum("sinh(2^k*x)^k/k!", 0));
  }
}
