package irvine.oeis.a290;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A290771 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of the continued fraction 1/(1 - x/(1 - x^(2^k)/(1 - x^(3^k)/(1 - x^(4^k)/(1 - x^(5^k)/(1 - ...)))))).
 * @author Gregory Morse
 */
public class A290771 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A290771() {
    super(0, k -> Series.create(new MonomialContinuedFraction(j -> Z.ONE, j -> Z.valueOf(j).pow(k))));
  }
}
