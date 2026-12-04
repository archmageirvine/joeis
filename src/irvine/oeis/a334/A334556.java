package irvine.oeis.a334;

import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A334556 Numbers whose binary expansion generates rotationally symmetric XOR-triangles.
 * @author Gregory Morse
 */
public class A334556 extends Sequence1 {

  private int mWidth = -1;
  private List<Z> mBasis = Collections.emptyList();
  private Z mIndex = Z.ZERO;
  private Z mLimit = Z.ZERO;

  @Override
  public Z next() {
    if (mWidth < 0) {
      mWidth = 0;
      return Z.ZERO;
    }
    while (mIndex.equals(mLimit)) {
      mBasis = XorTriangle.basis(++mWidth);
      if (!mBasis.isEmpty()) {
        mIndex = Z.ZERO;
        mLimit = Z.ONE.shiftLeft(mBasis.size() - 1);
      }
    }
    Z res = mBasis.get(mBasis.size() - 1);
    for (int k = 0; k < mIndex.bitLength(); ++k) {
      if (mIndex.testBit(k)) {
        res = res.xor(mBasis.get(k));
      }
    }
    mIndex = mIndex.add(1);
    return res;
  }
}
