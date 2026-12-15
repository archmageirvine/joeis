package irvine.oeis.a290;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A290569
 * @author Gregory Morse
 */
public class A290569 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A290569() {
    super(0, k -> Series.create(new MonomialContinuedFraction(j -> Z.valueOf(j).pow(k), j -> Z.ONE)));
  }
}
