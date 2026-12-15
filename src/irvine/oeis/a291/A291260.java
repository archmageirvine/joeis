package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A291260
 * @author Gregory Morse
 */
public class A291260 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A291260() {
    super(0, k -> Series.create(new MonomialContinuedFraction(j -> Z.valueOf(2L * j).pow(k), j -> Z.ONE)));
  }
}
