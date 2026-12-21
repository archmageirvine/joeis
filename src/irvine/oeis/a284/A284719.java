package irvine.oeis.a284;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.a000.A000108;
import irvine.oeis.a005.A005802;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A284719 Number of indecomposable permutations avoiding the pattern 1234.
 * @author Gregory Morse
 */
public class A284719 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> total = Series.create(new A005802());
    final Series<Q> catalan = Series.create(new A000108());
    final Series<Q> rational = SeriesParser.parse("x^3/(1-x)^3+x^2/(1-x)^2+2*x/(1-x)-1");
    final Series<Q> correction = SQ.multiply(SeriesParser.parse("2*x/(1-x)"), catalan);
    return SQ.add(rational, SQ.subtract(total, correction));
  }

  /** Construct the sequence. */
  public A284719() {
    super(1, gf());
  }
}
