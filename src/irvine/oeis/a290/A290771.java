package irvine.oeis.a290;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A290771
 * @author Gregory Morse
 */
public class A290771 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A290771() {
    super(0, k -> Series.create(new MonomialContinuedFraction(j -> Z.ONE, j -> Z.valueOf(j).pow(k))));
  }
}
