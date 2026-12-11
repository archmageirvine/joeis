package irvine.oeis.a380;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a053.A053669;

/**
 * A380539 The second smallest prime not dividing n.
 * @author Gregory Morse
 */
public class A380539 extends CachedSequence {
  private final A053669 mFirst = new A053669();
  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A380539() {
    super(1);
  }

  @Override
  protected Z compute(final Z n) {
    Z p = mPrime.nextPrime(mFirst.a(n));
    while (n.mod(p).isZero()) {
      p = mPrime.nextPrime(p);
    }
    return p;
  }
}
