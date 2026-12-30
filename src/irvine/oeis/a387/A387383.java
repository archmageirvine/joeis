package irvine.oeis.a387;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A387383 Numbers k such that the cumulative sums of the k-th composition in graded reverse lexicographic order ("standard order", see A066099) do not cover all residue classes modulo p for any prime p; i.e., such that (0, x_1, ..., x_1+...+x_j) is an admissible prime tuple pattern, where (x_1, ..., x_j) is the k-th composition.
 * @author Gregory Morse
 */
public class A387383 extends Sequence1 {

  private final ArrayList<Z> mPatterns = new ArrayList<>();
  private int mBit = -1;
  private int mLimit = 0;
  private int mIndex = 0;

  @Override
  public Z next() {
    if (mPatterns.isEmpty()) {
      mPatterns.add(Z.ZERO);
      return Z.ZERO;
    }
    while (true) {
      if (mIndex == mLimit) {
        mBit += 2;
        mLimit = mPatterns.size();
        mIndex = 0;
      }
      // Reflect the prefix sums about the total: the nonzero shifts
      // are the set bit positions plus one. Every subset is admissible.
      final Z candidate = mPatterns.get(mIndex++).setBit(mBit);
      final int[] shifts = new int[candidate.bitCount() + 1];
      int i = 0;
      for (int j = 1; j <= mBit; j += 2) {
        if (candidate.testBit(j)) {
          shifts[++i] = j + 1;
        }
      }
      if (A387381.obstruction(shifts) == 0) {
        mPatterns.add(candidate);
        return candidate;
      }
    }
  }
}
