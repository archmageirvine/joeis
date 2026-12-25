package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Complementary pair generating two terms of the first column per new term of the second.
 * @author Gregory Morse
 */
public class DoublingComplementaryPair extends Sequence0 {
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE, Z.TWO));
  private final List<Z> mB = new ArrayList<>(List.of(Z.THREE));
  private final Set<Z> mUsed = new HashSet<>(List.of(Z.ONE, Z.TWO, Z.THREE));
  private final boolean mSecond;
  private Z mLeast = Z.ONE;
  private int mN = -1;

  /**
   * Choose the reported column.
   * @param second whether to return the second column
   */
  protected DoublingComplementaryPair(final boolean second) {
    mSecond = second;
  }

  @Override
  public Z next() {
    final List<Z> output = mSecond ? mB : mA;
    ++mN;
    while (output.size() <= mN) {
      final int n = mB.size();
      while (mUsed.remove(mLeast)) {
        mLeast = mLeast.add(1);
      }
      final Z b = mLeast;
      mLeast = mLeast.add(1);
      mB.add(b);
      final Z even = mA.get(n).multiply(3).add(b);
      mA.add(even);
      final Z odd = mA.get(n + 1).multiply(3).add(n);
      mA.add(odd);
      mUsed.add(even);
      mUsed.add(odd);
    }
    return output.get(mN);
  }
}
