package irvine.oeis.a290;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a000.A000330;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A290430 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of (Sum_{j&gt;=0} x^(j*(j+1)*(2*j+1)/6))^k.
 * @author Gregory Morse
 */
public class A290430 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A290430() {
    super(0, k -> RING.pow(Series.create(new CharacteristicFunction(0, new A000330())), k));
  }
}
