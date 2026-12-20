package irvine.oeis.a004;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a005.A005568;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A004304 Number of nonseparable planar tree-rooted maps with n edges.
 * @author Sean A. Irvine
 */
public class A004304 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> s = Series.create((Sequence) new A005568());
    return SQ.substitute(s, SQ.reversion(SQ.shift(SQ.multiply(s, s), 1)));
  }

  /** Construct the sequence. */
  public A004304() {
    super(0, gf());
  }
}
