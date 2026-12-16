package irvine.oeis.a306;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A306489 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals, where column k is the expansion of 1/(1 - Sum_{d|k} x^d).
 * @author Gregory Morse
 */
public class A306489 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A306489() {
    super(1, k -> RING.inverse(Series.create(new LambdaSequence(0, n -> n == 0 ? Z.ONE : k % n == 0 ? Z.NEG_ONE : Z.ZERO))));
  }
}
