package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A291260 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of continued fraction 1/(1 - 2^k*x/(1 - 4^k*x/(1 - 6^k*x/(1 - 8^k*x/(1 - 10^k*x/(1 - ...)))))).
 * @author Gregory Morse
 */
public class A291260 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A291260() {
    super(0, k -> Series.create(new MonomialContinuedFraction(j -> Z.valueOf(2L * j).pow(k), j -> Z.ONE)));
  }
}
