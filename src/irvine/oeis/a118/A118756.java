package irvine.oeis.a118;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.prime.HomePrimeMultiplicity;

/**
 * A118756 a(n) = smallest prime p such that p is the home prime (cf. A037274) of exactly n natural numbers.
 * @author Gregory Morse
 */
public class A118756 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final Map<Integer, Long> mFirst = new HashMap<>();
  private long mP = 1;
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    while (!mFirst.containsKey(mN)) {
      mP = mPrime.nextPrime(mP);
      mFirst.putIfAbsent(HomePrimeMultiplicity.multiplicity(mPrime, mP), mP);
    }
    return Z.valueOf(mFirst.get(mN));
  }
}
