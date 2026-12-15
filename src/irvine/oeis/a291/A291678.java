package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A291678
 * @author Gregory Morse
 */
public class A291678 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A291678() {
    super(0, k -> RING.pow(RING.inverse(Series.create(new MonomialContinuedFraction(j -> Z.NEG_ONE, Z::valueOf))), k));
  }
}
