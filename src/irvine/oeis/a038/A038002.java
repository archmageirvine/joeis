package irvine.oeis.a038;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a000.A000107;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A038002 Number of connected functions on n points with a single labeled point.
 * @author Sean A. Irvine
 */
public class A038002 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> s = new A000107().s();
    return SQ.multiply(s, SQ.add(SQ.one(), s));
  }

  /** Construct the sequence. */
  public A038002() {
    super(0, gf());
  }
}
