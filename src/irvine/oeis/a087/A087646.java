package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Conjectural;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence2;
import irvine.oeis.a001.A001597;
import irvine.oeis.a023.A023057;
import irvine.util.array.DynamicArray;

/**
 * A087646 a(n) is the first term of the first run of exactly n non-perfect-powers.
 * @author Sean A. Irvine
 */
public class A087646 extends Sequence2 implements Conjectural {

  private final DynamicArray<Z> mFirsts = new DynamicArray<>();
  private final Sequence mPPSequence = new A001597();
  private Z mPP = mPPSequence.next();
  private final Sequence mZeros = new A023057();
  private int mZ = mZeros.next().intValueExact() - 1;
  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == mZ) {
      mZ = mZeros.next().intValueExact() - 1;
      return Z.ZERO;
    }
    while (mFirsts.get(mN) == null) {
      final Z t = mPP;
      mPP = mPPSequence.next();
      final int d = mPP.subtract(t).intValueExact() - 1;
      if (mFirsts.get(d) == null) {
        mFirsts.set(d, t.add(1));
      }
    }
    return mFirsts.get(mN);
  }
}

