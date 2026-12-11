package irvine.oeis.a292;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.a126.A126869;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A292627 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(k*x)*BesselI(0,2*x).
 * @author Gregory Morse
 */
public class A292627 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A292627() {
    super(0, 0, 0,
      k -> SQ.multiply(SeriesParser.parse("exp(" + k + "*x)"), Series.createEgf(new A126869())));
  }
}
