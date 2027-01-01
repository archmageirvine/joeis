package irvine.oeis.a197;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A197861 Prime divisor of n which appears the fewest times previously in the sequence, with ties to the smaller prime.
 * @author Gregory Morse
 */
public class A197861 extends Sequence2 {

  private final Map<Z, Long> mCounts = new HashMap<>();
  private final boolean mLarger;
  private long mN = 1;

  /**
   * Construct the sequence.
   * @param larger prefer the larger prime on ties
   */
  protected A197861(final boolean larger) {
    mLarger = larger;
  }

  /** Construct the sequence. */
  public A197861() {
    this(false);
  }

  @Override
  public Z next() {
    long min = Long.MAX_VALUE;
    Z best = null;
    for (final Z p : Jaguar.factor(++mN).toZArray()) {
      final long count = mCounts.getOrDefault(p, 0L);
      if (count < min || (mLarger && count == min)) {
        min = count;
        best = p;
      }
    }
    mCounts.put(best, min + 1);
    return best;
  }
}
