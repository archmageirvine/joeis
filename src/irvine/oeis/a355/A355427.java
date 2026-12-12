package irvine.oeis.a355;

import irvine.math.series.Series;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A355427 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. 1/(1 - Sum_{j=1..k} (exp(j*x) - 1)/j).
 * @author Gregory Morse
 */
public class A355427 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A355427() {
    super(0, 0, 0,
      k -> SQ.divide(SQ.one(), SQ.subtract(SQ.one(), Series.createSum("(exp(k*x)-1)/k", 1, n -> (long) k))));
  }
}
