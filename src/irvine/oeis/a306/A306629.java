package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A306629
 * @author Gregory Morse
 */
public class A306629 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A306629() {
    super(0, k -> RING.inverse(Series.create(new LambdaSequence(0, n -> Functions.FACTORIAL.z(n).pow(k)))));
  }
}
