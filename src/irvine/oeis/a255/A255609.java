package irvine.oeis.a255;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A255609 a(1)=2; a(n) = the smallest prime p such that a(n)-a(n-1) is semiprime (A001358).
 * @author Gregory Morse
 */
public class A255609 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final int mOmega;
  private final Z mStart;
  private Z mP = null;

  protected A255609(final int omega, final long start) {
    mOmega = omega;
    mStart = Z.valueOf(start);
  }

  /** Construct the sequence. */
  public A255609() {
    this(2, 2);
  }

  @Override
  public Z next() {
    if (mP == null) {
      mP = mStart;
    } else {
      final Z prev = mP;
      do {
        mP = mPrime.nextPrime(mP);
      } while (Functions.BIG_OMEGA.l(mP.subtract(prev)) != mOmega);
    }
    return mP;
  }
}
