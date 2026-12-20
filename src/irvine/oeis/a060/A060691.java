package irvine.oeis.a060;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.a000.A000984;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A060691 Expansion of AGM(1,1-8x) (where AGM denotes the arithmetic-geometric mean).
 * @author Sean A. Irvine
 */
public class A060691 extends IntegerGfSequence {

  private static Series<Q> gf() {
    // One Landen step gives 1/AGM = Sum binomial(2k,k)^2 t^(2k)/(1-4x),
    // where t = x/(1-4x).
    final Series<Q> central = Series.create(new A000984());
    final Series<Q> squares = SQ.hadamardMultiply(central, central);
    final Series<Q> a = SeriesParser.parse("1-4*x");
    return SQ.divide(a, SQ.substitute(squares, SQ.pow(SQ.divide(SQ.x(), a), 2)));
  }

  /** Construct the sequence. */
  public A060691() {
    super(0, gf());
  }
}
