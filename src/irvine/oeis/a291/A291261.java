package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A291261
 * @author Gregory Morse
 */
public class A291261 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A291261() {
    super(0, k -> Series.create(new MonomialContinuedFraction(j -> Z.valueOf(2L * j - 1).pow(k), j -> Z.ONE)));
  }
}
