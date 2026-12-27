package irvine.oeis.a256;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.GreedyRepresentation.Statistic;

/**
 * A256913 Enhanced squares representations for k = 0, 1, 2, ...,  concatenated.
 * @author Gregory Morse
 */
public class A256913 extends Sequence0 {

  private final Statistic mStatistic;
  private final Deque<Z> mTerms = new ArrayDeque<>();
  private Z mN = Z.NEG_ONE;

  protected A256913(final Statistic statistic) {
    mStatistic = statistic;
  }

  /** Construct the sequence. */
  public A256913() {
    this(Statistic.TERMS);
  }

  @Override
  public Z next() {
    if (mTerms.isEmpty()) {
      mN = mN.add(1);
      Z r = mN;
      Z limit = r;
      do {
        // Distinct summands: in particular 8 = 4 + 3 + 1, not 4 + 4.
        final Z t = limit.compareTo(Z.valueOf(4)) < 0 ? limit : limit.sqrt().square();
        mTerms.add(t);
        r = r.subtract(t);
        limit = r.min(t.subtract(1));
      } while (!r.isZero());
    }
    if (mStatistic == Statistic.TERMS) {
      return mTerms.removeFirst();
    }
    final Z result = mStatistic == Statistic.TRACE ? mTerms.getLast() : Z.valueOf(mTerms.size());
    mTerms.clear();
    return result;
  }
}
