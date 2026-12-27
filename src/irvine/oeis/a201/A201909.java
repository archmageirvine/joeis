package irvine.oeis.a201;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A201909 Irregular triangle of 3^k mod prime(n).
 * @author Gregory Morse
 */
public class A201909 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final int mBase;
  private long mP = 1;
  private long mPower = 1;

  protected A201909(final int base) {
    mBase = base;
  }

  /** Construct the sequence. */
  public A201909() {
    this(3);
  }

  @Override
  public Z next() {
    if (mPower == 1) {
      mP = mPrime.nextPrime(mP);
      if (mBase == mP) {
        return Z.ZERO;
      }
    }
    final Z res = Z.valueOf(mPower);
    mPower = res.multiply(mBase).mod(mP);
    return res;
  }
}
