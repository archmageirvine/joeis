package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A291678 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of k-th power of continued fraction 1 + x/(1 + x^2/(1 + x^3/(1 + x^4/(1 + x^5/(1 + ...))))).
 * @author Gregory Morse
 */
public class A291678 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A291678() {
    super(0, k -> RING.pow(RING.inverse(Series.create(new MonomialContinuedFraction(j -> Z.NEG_ONE, Z::valueOf))), k));
  }
}
