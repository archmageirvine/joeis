package irvine.oeis.a047;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A047995 Number of impartial misere games born on or before day n.
 * @author Gregory Morse
 */
public class A047995 extends Sequence0 {

  private List<Integer> mGames = new ArrayList<>();
  private boolean mFirst = true;
  private int mLosing = 0;

  // A set reduces to an earlier game if it contains all its options
  // and every extra option permits a reply to that earlier game.
  // Reduction to zero also requires a win for the next player.
  private boolean reduced(final int set, final int[] parents) {
    for (int k = 0; k < parents.length; ++k) {
      final int options = mGames.get(k);
      if (set != options && (set & ~parents[k]) == options && (options != 0 || (set & mLosing) != 0)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    final int size = mGames.size();
    if (size >= Integer.SIZE - 1) {
      throw new UnsupportedOperationException();
    }
    final int[] parents = new int[size];
    for (int i = 0; i < size; ++i) {
      for (int j = mGames.get(i); j != 0; j &= j - 1) {
        parents[Integer.numberOfTrailingZeros(j)] |= 1 << i;
      }
    }
    final List<Integer> games = new ArrayList<>();
    final int[] freq = new int[size];
    int winning = 0;
    int losing = 0;
    int count = 0;
    for (int set = 0; set < 1 << size; ++set) {
      if (reduced(set, parents)) {
        final boolean win = set == 0 || (set & mLosing) != 0;
        if (count < Integer.SIZE - 1) {
          if (!win) {
            losing |= 1 << count;
          }
          games.add(set);
        }
        ++count;
        if ((set & 1) != 0 && win) {
          ++winning;
        }
        for (int j = set; j != 0; j &= j - 1) {
          ++freq[Integer.numberOfTrailingZeros(j)];
        }
      }
    }
    mGames = games;
    mLosing = losing;
    // Count one day ahead without storing the new power set. For
    // each old G, all nonempty subsets of its parents can be added
    // reversibly to its options. For zero exclude subsets consisting
    // only of winning options. The reduction classes are disjoint.
    Z total = Z.ONE.shiftLeft(count);
    for (int k = 0; k < size; ++k) {
      total = total.subtract(Z.ONE.shiftLeft(freq[k])).add(k == 0 ? Z.ONE.shiftLeft(winning) : Z.ONE);
    }
    return total;
  }
}
