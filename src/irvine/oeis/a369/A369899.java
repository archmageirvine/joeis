package irvine.oeis.a369;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A369899 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number that is a substring of the sum of all previous terms.
 * @author Gregory Morse
 */
public class A369899 extends Sequence1 {

  private final int mBase;
  private final Set<Z> mUsed = new HashSet<>();
  private Z mSum = Z.ZERO;

  protected A369899(final int base) {
    mBase = base;
  }

  /** Construct the sequence. */
  public A369899() {
    this(10);
  }

  @Override
  public Z next() {
    if (mUsed.size() < 2) {
      final Z t = Z.valueOf(mUsed.size() + 1);
      mUsed.add(t);
      mSum = mSum.add(t);
      return t;
    }
    final String s = mSum.toString(mBase);
    for (int len = 1; len <= s.length(); ++len) {
      Z best = null;
      for (int j = 0; j + len <= s.length(); ++j) {
        if (s.charAt(j) != '0') {
          final Z t = new Z(s.substring(j, j + len), mBase);
          if (!mUsed.contains(t) && (best == null || best.compareTo(t) > 0)) {
            best = t;
          }
        }
      }
      if (best != null) {
        mUsed.add(best);
        mSum = mSum.add(best);
        return best;
      }
    }
    throw new IllegalStateException();
  }
}
