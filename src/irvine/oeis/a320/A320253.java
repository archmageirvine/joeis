package irvine.oeis.a320;

import irvine.math.series.Series;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A320253 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of e.g.f. 1/(1 + k - Sum_{j=1..k} exp(j*x)).
 * @author Gregory Morse
 */
public class A320253 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A320253() {
    super(0, 0, 0,
      k -> SQ.divide(SQ.one(), SQ.subtract(SQ.one(), Series.createSum("exp(k*x)-1", 1, n -> (long) k))));
  }
}
