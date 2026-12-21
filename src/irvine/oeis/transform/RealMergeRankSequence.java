package irvine.oeis.transform;

import java.util.function.LongFunction;
import java.util.function.Supplier;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.q.HarmonicSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Positions of a strictly increasing stream in its merge with a disjoint stream.
 * @author Gregory Morse
 */
public class RealMergeRankSequence extends Sequence1 {
  private final Supplier<CR> mPrimary;
  private final Supplier<CR> mOther;
  private CR mHead;
  private Z mRank = Z.ZERO;

  /**
   * Construct the sequence, assuming the two streams have no common value.
   * @param primary stream whose positions are sought
   * @param other second stream
   */
  protected RealMergeRankSequence(final Supplier<CR> primary, final Supplier<CR> other) {
    mPrimary = primary;
    mOther = other;
    mHead = other.get();
  }

  private static Supplier<CR> indexed(final LongFunction<CR> factory) {
    return new Supplier<>() {
      private long mN = 0;

      @Override
      public CR get() {
        return factory.apply(++mN);
      }
    };
  }

  protected static Supplier<CR> harmonics() {
    final HarmonicSequence h = new HarmonicSequence();
    return () -> CR.valueOf(h.nextQ());
  }

  protected static Supplier<CR> logarithms() {
    return indexed(n -> CR.valueOf(n).log());
  }

  protected static Supplier<CR> primeIndex() {
    return indexed(n -> CR.valueOf(Functions.PRIME_PI.z(n).add(n)));
  }

  protected static Supplier<CR> primeEstimate() {
    return indexed(n -> {
      final CR next = CR.valueOf(Z.valueOf(n).add(1));
      return next.divide(next.log()).add(CR.valueOf(n));
    });
  }

  private static int compare(final CR a, final CR b) {
    final CR diff = a.subtract(b);
    for (int bits = 24; ; bits += 24) {
      final int sign = diff.getApprox(-bits).signum();
      if (sign != 0) {
        return sign;
      }
    }
  }

  @Override
  public Z next() {
    final CR value = mPrimary.get();
    while (compare(mHead, value) < 0) {
      mHead = mOther.get();
      mRank = mRank.add(1);
    }
    mRank = mRank.add(1);
    return mRank;
  }
}
