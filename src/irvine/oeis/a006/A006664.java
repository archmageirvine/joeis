package irvine.oeis.a006;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a001.A001246;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A006664 Number of irreducible systems of meanders.
 * @author Sean A. Irvine
 */
public class A006664 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> s = Series.create((Sequence) new A001246());
    return SQ.substitute(s, SQ.reversion(SQ.shift(SQ.multiply(s, s), 1)));
  }

  /** Construct the sequence. */
  public A006664() {
    super(0, gf());
  }
}
