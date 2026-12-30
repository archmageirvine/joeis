package irvine.oeis.a307;

import java.util.ArrayList;
import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A307281 a(n) = second coordinate m of P-position (n,m) in Maharaja Nim.
 * @author Gregory Morse
 */
public class A307281 extends Sequence0 {

  private final ArrayList<Integer> mPartner = new ArrayList<>();
  private final BitSet mUsed = new BitSet();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= mPartner.size() || mPartner.get(mN) < 0) {
      // Pair the first unused coordinate with the least free partner
      // not attacked on a diagonal or by a forward knight move.
      int d = mUsed.nextClearBit(0);
      int y = mN + d;
      while ((y < mPartner.size() && mPartner.get(y) >= 0)
        || (mN >= 1 && mPartner.get(mN - 1) == y - 2)
        || (mN >= 2 && mPartner.get(mN - 2) == y - 1)) {
        d = mUsed.nextClearBit(d + 1);
        y = Math.addExact(mN, d);
      }
      while (mPartner.size() <= y) {
        mPartner.add(-1);
      }
      mPartner.set(mN, y);
      mPartner.set(y, mN);
      mUsed.set(d);
    }
    return Z.valueOf(mPartner.get(mN));
  }
}
