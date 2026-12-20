package irvine.oeis.a028;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000700;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A028533 Character of extremal vertex operator algebra of rank 15/2.
 * @author Sean A. Irvine
 */
public class A028533 extends IntegerGfSequence {

  private static Series<Q> gf(final int r) {
    // After normalization the two fractional powers differ by exactly one.
    final Series<Q> a = Series.create((Sequence) new A000700());
    return SQ.subtract(SQ.pow(a, r), SQ.multiply(SQ.shift(SQ.pow(a, r - 24), 1), new Q(r)));
  }

  A028533(final int twiceRank) {
    super(0, gf(twiceRank));
  }

  /** Construct the sequence. */
  public A028533() {
    this(25);
  }
}
