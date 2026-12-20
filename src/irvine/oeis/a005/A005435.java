package irvine.oeis.a005;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A005435 Number of column-convex polyominoes with perimeter 2n+2.
 * @author Sean A. Irvine
 */
public class A005435 extends IntegerGfSequence {

  private static Series<Q> gf() {
    // Use x for the square of the perimeter variable and normalize both radicals.
    final Series<Q> c = SeriesParser.parse("sqrt(1-6*x+x^2)");
    final Series<Q> ec = SQ.multiply(SeriesParser.parse("x^2-1"), c);
    final Series<Q> f = SeriesParser.parse("1-x-x^2+x^3");
    final Series<Q> u = SQ.sqrt(SQ.divide(SQ.subtract(f, ec), Q.TWO));
    final Series<Q> v = SQ.sqrt(SQ.divide(SQ.shift(SQ.add(f, ec), -1), Q.TWO));
    final Series<Q> a = SeriesParser.parse("21-68*x+82*x^2-40*x^3+5*x^4");
    final Series<Q> b = SQ.multiply(SeriesParser.parse("3-3*x-3*x^2+3*x^3"), c);
    final Series<Q> d = SQ.multiply(SeriesParser.parse("18-36*x+18*x^2"), u);
    final Series<Q> g = SQ.multiply(SeriesParser.parse("2*x^3-2*x"), v);
    return SQ.shift(SQ.divide(SQ.subtract(SQ.subtract(a, b), SQ.add(d, g)), SeriesParser.parse("72-152*x+92*x^2-8*x^3")), -1);
  }

  /** Construct the sequence. */
  public A005435() {
    super(1, gf());
  }
}
