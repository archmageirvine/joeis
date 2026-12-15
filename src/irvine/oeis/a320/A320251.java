package irvine.oeis.a320;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A320251
 * @author Gregory Morse
 */
public class A320251 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A320251() {
    super(0, k -> RING.inverse(Series.create(new LambdaSequence(0, n -> n == 0 ? Z.ONE : Z.valueOf(n).pow(k).negate()))));
  }
}
