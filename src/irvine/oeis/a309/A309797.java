package irvine.oeis.a309;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.BitSet;

/**
 * A309797 Lexicographically earliest sequence of positive integers such that for any n &gt; 0 there are no more than a(n) numbers k &gt; 0 such that a(n + k) = a(n + 2*k).
 * @author Gregory Morse
 */
public class A309797 extends Sequence1 {

  private final ArrayList<Integer> mTerms = new ArrayList<>();
  private final ArrayList<Integer> mRemaining = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size();
    final BitSet seen = new BitSet();
    for (int k = 1; k <= n / 2; ++k) {
      if (mRemaining.get(n - 2 * k) == 0) {
        seen.set(mTerms.get(n - k));
      }
    }
    final int t = seen.nextClearBit(1);
    // Each new equality uses one allowance at its starting index.
    for (int k = 1; k <= n / 2; ++k) {
      if (mTerms.get(n - k) == t) {
        final int i = n - 2 * k;
        mRemaining.set(i, mRemaining.get(i) - 1);
      }
    }
    mTerms.add(t);
    mRemaining.add(t);
    return Z.valueOf(t);
  }
}
