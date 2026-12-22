package irvine.oeis.a284;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.a000.A000108;
import irvine.oeis.a005.A005802;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A284717 Number of indecomposable permutations avoiding the pattern 2134.
 * @author Gregory Morse
 */
public class A284717 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> total = Series.create(new A005802());
    final Series<Q> catalan = Series.create(new A000108());
    final Series<Q> rational = SeriesParser.parse("-1+2*x+x^2/(1-x)");
    return SQ.add(rational, SQ.subtract(SQ.multiply(SeriesParser.parse("1-x"), total), SQ.shift(catalan, 1)));
  }

  /** Construct the sequence. */
  public A284717() {
    super(1, gf());
  }
}
