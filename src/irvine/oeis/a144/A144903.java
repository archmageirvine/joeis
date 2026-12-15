package irvine.oeis.a144;

import irvine.math.series.Series;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A144903
 * @author Gregory Morse
 */
public class A144903 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A144903() {
    super(0, k -> RING.shift(RING.divide(quadratic(-1, 0), RING.multiply(Series.toQ(Series.create(1, -1, 0, -1)), RING.pow(quadratic(-1, 0), k))), 1));
  }
}
