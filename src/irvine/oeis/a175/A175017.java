package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayDeque;
import java.util.Queue;

/**
 * A175017 Primes p containing the string "13" and sum of digits sod(p) = 13.
 * @author Gregory Morse
 */
public class A175017 extends Sequence1 {

  private final Queue<Z> mTerms = new ArrayDeque<>();
  private int mLength = 0;

  private void search(final Z prefix, final int left, final int sum, final boolean one, final boolean found) {
    if (left == 0) {
      if (found && sum == 0 && prefix.isProbablePrime()) {
        mTerms.add(prefix);
      }
      return;
    }
    if (!found && (left < (one ? 1 : 2) || sum < (one ? 3 : 4))) {
      return;
    }
    final Z t = prefix.multiply(10);
    for (int d = Math.max(prefix.isZero() ? 1 : 0, sum - 9 * (left - 1)); d <= Math.min(sum, 9); ++d) {
      search(t.add(d), left - 1, sum - d, d == 1, found || (one && d == 3));
    }
  }

  @Override
  public Z next() {
    while (mTerms.isEmpty()) {
      search(Z.ZERO, ++mLength, 13, false, false);
    }
    return mTerms.remove();
  }
}
