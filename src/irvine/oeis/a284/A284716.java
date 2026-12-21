package irvine.oeis.a284;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.a005.A005802;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A284716 Number of indecomposable permutations avoiding the pattern 2143.
 * @author Gregory Morse
 */
public class A284716 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> total = Series.create(new A005802());
    return SQ.add(Series.create("-1+2*x"), SQ.multiply(SeriesParser.parse("(1-x)^2"), total));
  }

  /** Construct the sequence. */
  public A284716() {
    super(1, gf());
  }
}
