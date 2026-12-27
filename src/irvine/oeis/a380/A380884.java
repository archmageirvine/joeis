package irvine.oeis.a380;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A380884 Primes p such that there is an m &lt; 10 for which m*p contains every decimal digit of p.
 * @author Gregory Morse
 */
public class A380884 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mP = Z.ONE;

  /** Construct the sequence. */
  public A380884() {
    super();
  }

  @Override
  public Z next() {
    do {
      mP = mPrime.nextPrime(mP);
    } while (A380885.leastMultiple(mP).equals(mP.multiply(10)));
    return mP;
  }
}
