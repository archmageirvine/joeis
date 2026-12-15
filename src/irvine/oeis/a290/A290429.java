package irvine.oeis.a290;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a000.A000292;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A290429
 * @author Gregory Morse
 */
public class A290429 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A290429() {
    super(0, k -> RING.pow(Series.create(new CharacteristicFunction(0, new A000292())), k));
  }
}
