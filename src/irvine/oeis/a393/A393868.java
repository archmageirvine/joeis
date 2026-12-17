package irvine.oeis.a393;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A393868 Runs of consecutive odd/even terms in A393866.
 * @author Gregory Morse
 */
public class A393868 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mP = 2;
  private Z mBits = Z.THREE;
  private int mN = 0;
  private boolean mOdd = true;

  // Bit k is the coefficient of x^k in A393866 modulo 2.
  private boolean nextParity() {
    if (++mN == 1) {
      return true;
    }
    mP = mPrime.nextPrime(mP);
    // For odd p, [x^n] A^p = [x^(n-1)] A^p modulo 2. The unknown
    // coefficient occurs once modulo 2, only on the left. Multiply
    // the known prefix by A(x^(2^j)) for each remaining set bit of p.
    Z product = mBits;
    for (long step = 2; step <= mN && step <= mP; step *= 2) {
      if ((mP & step) != 0) {
        final Z old = product;
        for (int k = 1; k <= mN / step; ++k) {
          if (mBits.testBit(k)) {
            product = product.xor(old.shiftLeft(k * step));
          }
        }
        product = product.and(Z.ONE.shiftLeft(mN + 1).subtract(1));
      }
    }
    if (product.testBit(mN) != product.testBit(mN - 1)) {
      mBits = mBits.setBit(mN);
      return true;
    }
    return false;
  }

  @Override
  public Z next() {
    int length = 1;
    while (nextParity() == mOdd) {
      ++length;
    }
    mOdd = !mOdd;
    return Z.valueOf(length);
  }
}
