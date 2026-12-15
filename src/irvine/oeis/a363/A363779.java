package irvine.oeis.a363;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a000.A000578;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A363779
 * @author Gregory Morse
 */
public class A363779 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A363779() {
    super(0, k -> RING.pow(RING.inverse(Series.create(new CharacteristicFunction(0, new A000578()))), k));
  }
}
