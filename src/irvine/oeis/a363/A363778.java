package irvine.oeis.a363;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a000.A000290;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A363778 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of 1/(Sum_{j&gt;=0} x^(j^2))^k.
 * @author Gregory Morse
 */
public class A363778 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A363778() {
    super(0, k -> RING.pow(RING.inverse(Series.create(new CharacteristicFunction(0, new A000290()))), k));
  }
}
