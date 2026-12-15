package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A291207
 * @author Gregory Morse
 */
public class A291207 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A291207() {
    super(0, k -> Series.create(new MonomialContinuedFraction(j -> Z.valueOf(j).pow(k).multiply((j & 1) == 0 ? 1 : -1), j -> Z.ONE)));
  }
}
