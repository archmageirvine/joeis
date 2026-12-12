package irvine.oeis.a384;

import irvine.math.series.Series;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A384788 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of e.g.f. B(x)^k, where B(x) is the e.g.f. of A384787.
 * @author Gregory Morse
 */
public class A384788 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A384788() {
    super(0, 0, 0,
      k -> SQ.pow(Series.createEgf(new A384787()), k));
  }
}
