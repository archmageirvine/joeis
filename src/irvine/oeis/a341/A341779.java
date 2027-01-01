package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a046.A046642;

/**
 * A341779 Numbers k such that k and k+1 are both anti-tau numbers (A046642).
 * @author Gregory Morse
 */
public class A341779 extends Sequence1 {

  private final A046642 mAntiTau = new A046642();
  private Z mRoot = Z.ZERO;
  private Z mPending;

  @Override
  public Z next() {
    // The even member is coprime to its divisor count, so it must be a square.
    while (true) {
      if (mPending != null) {
        final Z n = mPending;
        mPending = null;
        if (mAntiTau.is(n.add(1))) {
          return n;
        }
      }
      mRoot = mRoot.add(2);
      final Z square = mRoot.square();
      if (mAntiTau.is(square)) {
        mPending = square;
        if (mAntiTau.is(square.subtract(1))) {
          return square.subtract(1);
        }
      }
    }
  }
}
