package irvine.oeis.a396;

import irvine.math.series.Series;
import irvine.oeis.a087.A087961;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A396860 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of e.g.f. B(x)^k, where B(x) is the e.g.f. of A087961.
 * @author Gregory Morse
 */
public class A396860 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A396860() {
    super(0, 0, 0,
      k -> SQ.pow(Series.createEgf(new A087961()), k));
  }
}
