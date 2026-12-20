package irvine.oeis.a096;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A096621 Numbers of distinct minimal toss sequences modulo rotation and conjugation.
 * @author Georg Fischer
 */
public class A096621 extends Sequence1 {

  private int mN = 0;

  // Identify rotations of the full toss string, reversal, and exchange of heads and tails.
  private Z canonical(final StringBuilder word) {
    final int len = word.length();
    final Z mask = Z.ONE.shiftLeft(len).subtract(1);
    Z best = mask;
    for (int i = 0; i < 2; ++i) {
      Z v = new Z(word.toString(), 2);
      for (int j = 0; j < len; ++j) {
        best = best.min(v).min(mask.subtract(v));
        v = v.divide2().add(v.isOdd() ? Z.ONE.shiftLeft(len - 1) : Z.ZERO);
      }
      word.reverse();
    }
    return best;
  }

  private void search(final Set<Z> seen, final StringBuilder word, final boolean[] used, final int suffix) {
    if (word.length() == used.length + mN - 1) {
      seen.add(canonical(word));
      return;
    }
    for (int bit = 0; bit <= 1; ++bit) {
      final int block = (2 * suffix + bit) & (used.length - 1);
      final boolean full = word.length() + 1 >= mN;
      if (!full || !used[block]) {
        word.append(bit);
        used[block] = full;
        search(seen, word, used, block);
        used[block] = false;
        word.setLength(word.length() - 1);
      }
    }
  }

  @Override
  public Z next() {
    final Set<Z> seen = new HashSet<>();
    search(seen, new StringBuilder(), new boolean[Z.ONE.shiftLeft(++mN).intValueExact()], 0);
    return Z.valueOf(seen.size());
  }
}
