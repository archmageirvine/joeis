package irvine.oeis.a292;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.a001.A001405;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A292630 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of e.g.f. exp(k*x)*(BesselI(0,2*x) + BesselI(1,2*x)).
 * @author Gregory Morse
 */
public class A292630 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A292630() {
    super(0, 0, 0,
      k -> SQ.multiply(SeriesParser.parse("exp(" + k + "*x)"), Series.createEgf(new A001405())));
  }
}
