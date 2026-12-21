package irvine.oeis.a257;

import java.util.HashMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A257502 Inverse permutation to A078783.
 * @author Gregory Morse
 */
public class A257502 extends Sequence0 {

  private final HashMap<Z, Z> mPositions = new HashMap<>();
  private Z mN = Z.ZERO;
  private Z mPosition = Z.ZERO;
  private Z mLast = Z.ZERO;
  private Z mGap = Z.ZERO;

  @Override
  public Z next() {
    final Z n = mN;
    mN = mN.add(1);
    if (n.isZero()) {
      return Z.ZERO;
    }
    while (!mPositions.containsKey(n)) {
      // n is the least unused value. If it is too close to the last
      // value, jump over the entire forbidden interval.
      Z k = n;
      if (mLast.subtract(k).abs().compareTo(mGap) <= 0) {
        k = mLast.add(mGap).add(1);
        while (mPositions.containsKey(k)) {
          k = k.add(1);
        }
      }
      mGap = k.subtract(mLast).abs();
      mLast = k;
      mPosition = mPosition.add(1);
      mPositions.put(k, mPosition);
    }
    return mPositions.remove(n);
  }
}
