package irvine.oeis.a367;

import java.util.HashSet;
import java.util.Set;
import java.util.function.ToIntBiFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.string.EditDist;

/**
 * A367812 Lexicographically earliest sequence of distinct nonnegative terms such that the Levenshtein distance (Ld) between a(n) and a(n+1) is equal to 2.
 * @author Gregory Morse
 */
public class A367812 extends Sequence1 {

  private final Set<Long> mUsed = new HashSet<>();
  private final ToIntBiFunction<String, String> mDistance;
  private long mTerm;

  /**
   * Construct the sequence.
   * @param start first term
   * @param distance required distance between adjacent terms, or negative to reject
   */
  protected A367812(final long start, final ToIntBiFunction<String, String> distance) {
    mTerm = start;
    mDistance = distance;
  }

  /** Construct the sequence. */
  public A367812() {
    this(0, (s, t) -> 2);
  }

  @Override
  public Z next() {
    if (!mUsed.isEmpty()) {
      final String s = Long.toString(mTerm);
      for (long k = 1; ; k = Math.incrementExact(k)) {
        if (!mUsed.contains(k)) {
          final String t = Long.toString(k);
          final int d = mDistance.applyAsInt(s, t);
          if (d >= Math.abs(s.length() - t.length()) && d <= Math.max(s.length(), t.length()) && EditDist.editDistance(s, t) == d) {
            mTerm = k;
            break;
          }
        }
      }
    }
    mUsed.add(mTerm);
    return Z.valueOf(mTerm);
  }
}
