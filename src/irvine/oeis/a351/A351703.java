package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.series.SeriesParser;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A351703 Square array T(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals, where column k is the expansion of e.g.f. 1/(1 - x^k * exp(x) / k!).
 * @author Gregory Morse
 */
public class A351703 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A351703() {
    super(0, 0, 1,
      k -> SeriesParser.parse("1/(1-x^" + k + "*exp(x)/" + Functions.FACTORIAL.z(k) + ")"));
  }
}
