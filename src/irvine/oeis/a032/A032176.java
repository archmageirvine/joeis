package irvine.oeis.a032;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a004.A004111;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A032176 Functions of n points with no symmetries.
 * @author Sean A. Irvine
 */
public class A032176 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> a = Series.create((Sequence) new A004111());
    return SQ.divide(SQ.subtract(SQ.one(), SQ.substitute(a, 2)), SQ.subtract(SQ.one(), a));
  }

  /** Construct the sequence. */
  public A032176() {
    super(1, gf());
  }
}
