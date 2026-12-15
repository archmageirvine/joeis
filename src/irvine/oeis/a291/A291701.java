package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A291701
 * @author Gregory Morse
 */
public class A291701 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A291701() {
    super(0, k -> RING.pow(RING.inverse(Series.create(new MonomialContinuedFraction(j -> Z.ONE, Z::valueOf))), k));
  }
}
