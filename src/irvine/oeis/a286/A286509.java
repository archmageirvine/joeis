package irvine.oeis.a286;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.MonomialContinuedFraction;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A286509
 * @author Gregory Morse
 */
public class A286509 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A286509() {
    super(0, k -> RING.pow(Series.create(new MonomialContinuedFraction(j -> Z.NEG_ONE, Z::valueOf)), k));
  }
}
