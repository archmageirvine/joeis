package irvine.oeis.a290;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a000.A000578;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A290054
 * @author Gregory Morse
 */
public class A290054 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A290054() {
    super(0, k -> RING.pow(Series.create(new CharacteristicFunction(0, new A000578())), k));
  }
}
