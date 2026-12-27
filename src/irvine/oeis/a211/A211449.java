package irvine.oeis.a211;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A211449 (p-1)/x, where p = prime(n) and x = ord(4,p), the smallest positive integer such that 4^x == 1 mod p.
 * @author Gregory Morse
 */
public class A211449 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final Z mBase;
  private Z mP = Z.ONE;

  protected A211449(final int base) {
    mBase = Z.valueOf(base);
  }

  /** Construct the sequence. */
  public A211449() {
    this(4);
  }

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    return mBase.mod(mP).isZero() ? Z.ZERO : mP.subtract(1).divide(Functions.ORDER.z(mP, mBase));
  }
}
