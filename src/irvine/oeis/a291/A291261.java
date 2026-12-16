package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A291261 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of continued fraction 1/(1 - x/(1 - 3^k*x/(1 - 5^k*x/(1 - 7^k*x/(1 - 9^k*x/(1 - ...)))))).
 * @author Gregory Morse
 */
public class A291261 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A291261() {
    super(0, k -> Series.create(new MonomialContinuedFraction(j -> Z.valueOf(2L * j - 1).pow(k), j -> Z.ONE)));
  }
}
