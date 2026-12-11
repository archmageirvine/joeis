package irvine.oeis.a294;

import irvine.math.series.Series;
import irvine.oeis.a000.A000108;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A294498 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of e.g.f. exp(2*k*x)*(BesselI(0,2*x) - BesselI(1,2*x))^k.
 * @author Gregory Morse
 */
public class A294498 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A294498() {
    super(0, 0, 0,
      k -> SQ.pow(Series.createEgf(new A000108()), k));
  }
}
