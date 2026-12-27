package irvine.oeis.a060;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A060134 Positions of permutations produced by the transposition sequence A060135 in A055089.
 * @author Gregory Morse
 */
public class A060134 extends Sequence0 {

  private final A060135 mTranspositions = new A060135();
  private final int[] mP = {0, 1, 2, 3};
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    final Z j = mTranspositions.next();
    if (j == null) {
      return null;
    }
    final int k = j.intValueExact();
    final int t = mP[k];
    mP[k] = mP[k - 1];
    mP[k - 1] = t;
    return Z.valueOf(A060135.rank(mP));
  }
}
