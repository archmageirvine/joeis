package irvine.oeis.a286;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A286932
 * @author Gregory Morse
 */
public class A286932 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A286932() {
    super(0, k -> Series.create(new MonomialContinuedFraction(j -> Z.valueOf(-k), Z::valueOf)));
  }
}
