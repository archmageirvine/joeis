package irvine.oeis.a291;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A291652
 * @author Gregory Morse
 */
public class A291652 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A291652() {
    super(0, k -> RING.pow(Series.create(new MonomialContinuedFraction(j -> Z.ONE, Z::valueOf)), k));
  }
}
