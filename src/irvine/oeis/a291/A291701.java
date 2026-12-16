package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A291701 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of k-th power of continued fraction 1 - x/(1 - x^2/(1 - x^3/(1 - x^4/(1 - x^5/(1 - ...))))).
 * @author Gregory Morse
 */
public class A291701 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A291701() {
    super(0, k -> RING.pow(RING.inverse(Series.create(new MonomialContinuedFraction(j -> Z.ONE, Z::valueOf))), k));
  }
}
