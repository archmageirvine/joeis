package irvine.oeis.a361;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a360.A360519;

/**
 * A361117 a(n) is the least k such that A360519(k) is divisible by the n-th prime number.
 * @author Gregory Morse
 */
public class A361117 extends AbstractSequence {

  /** Construct the sequence. */
  public A361117() {
    super(1);
  }

  private final Sequence mA = new A360519();
  private final Fast mPrime = new Fast();
  private Z mP = Z.ONE;
  private Z mTerm = mA.next();
  private long mN = 1;
  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    while (!mTerm.mod(mP).isZero()) {
      mTerm = mA.next();
      ++mN;
    }
    return Z.valueOf(mN);
  }
}
