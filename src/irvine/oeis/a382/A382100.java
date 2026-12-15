package irvine.oeis.a382;

import irvine.math.series.Series;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A382100
 * @author Gregory Morse
 */
public class A382100 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A382100() {
    super(0, k -> RING.inverse(Series.create(new LambdaSequence(0, n -> n == 0 ? Z.ONE : Binomial.binomial(k * n, n - 1).divide(n).negate()))));
  }
}
