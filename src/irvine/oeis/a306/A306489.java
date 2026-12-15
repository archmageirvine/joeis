package irvine.oeis.a306;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A306489
 * @author Gregory Morse
 */
public class A306489 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A306489() {
    super(1, k -> RING.inverse(Series.create(new LambdaSequence(0, n -> n == 0 ? Z.ONE : k % n == 0 ? Z.NEG_ONE : Z.ZERO))));
  }
}
