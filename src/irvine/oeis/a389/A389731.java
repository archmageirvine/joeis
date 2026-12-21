package irvine.oeis.a389;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.Sequence1;

/**
 * A389731 Standard composition numbers of finite arithmetic progressions.
 * @author Gregory Morse
 */
public class A389731 extends Sequence1 {

  private final boolean mPrependZero;
  private int mWeight = 0;
  private Iterator<Z> mRanks = Collections.singleton(Z.ZERO).iterator();

  /**
   * Construct the sequence.
   * @param prependZero require the progression to start at a prepended zero
   */
  protected A389731(final boolean prependZero) {
    mPrependZero = prependZero;
  }

  /** Construct the sequence. */
  public A389731() {
    this(false);
  }

  @Override
  public Z next() {
    if (!mRanks.hasNext()) {
      final List<Z> ranks = new ArrayList<>();
      ++mWeight;
      ranks.add(CompositionParts.rank(new int[] {mWeight}));
      for (int len = 2; len <= mWeight; ++len) {
        // A nondecreasing progression has weight len * first + binomial(len, 2) * step.
        final long triangle = (long) len * (len - 1) / 2;
        for (int step = 0; step * triangle <= mWeight - len; ++step) {
          final int rest = (int) (mWeight - step * triangle);
          if (rest % len == 0 && (!mPrependZero || rest / len == step)) {
            final int[] parts = new int[len];
            for (int k = 0; k < len; ++k) {
              parts[k] = rest / len + k * step;
            }
            ranks.add(CompositionParts.rank(parts));
            if (step > 0 && !mPrependZero) {
              ranks.add(CompositionParts.rank(CompositionParts.reverse(parts)));
            }
          }
        }
      }
      Collections.sort(ranks);
      mRanks = ranks.iterator();
    }
    return mRanks.next();
  }
}
