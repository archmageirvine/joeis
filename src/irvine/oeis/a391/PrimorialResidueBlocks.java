package irvine.oeis.a391;

import irvine.factor.prime.Fast;
import irvine.math.function.PrimorialResidues;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Block permutations from CRT packing and unpacking.
 * @author Gregory Morse
 */
abstract class PrimorialResidueBlocks extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final boolean mInverse;
  private Z mStart = Z.ONE;
  private Z mSize = Z.TWO;
  private Z mP = Z.TWO;
  private Z mColumn = Z.ZERO;
  private int mWidth = 1;

  PrimorialResidueBlocks(final boolean inverse) {
    mInverse = inverse;
  }

  @Override
  public Z next() {
    final Z result;
    if (mInverse) {
      final Z t = PrimorialResidues.decode(mWidth, mColumn);
      result = mStart.add(t.isZero() ? mSize : t).subtract(1);
    } else {
      result = mStart.add(PrimorialResidues.encode(mWidth, mColumn.add(1)));
    }
    mColumn = mColumn.add(1);
    if (mColumn.equals(mSize)) {
      mStart = mStart.add(mSize);
      mP = mPrime.nextPrime(mP);
      mSize = mSize.multiply(mP);
      mColumn = Z.ZERO;
      ++mWidth;
    }
    return result;
  }
}
