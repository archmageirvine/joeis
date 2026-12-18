package irvine.oeis.a070;

import java.util.HashMap;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A070018 a(n) = smallest prime p = prime(k) such that gcd( prime(k+1) - prime(k), prime(k+2) - prime(k+1) ) = 2n.
 * @author Georg Fischer
 */
public class A070018 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final HashMap<Long, Long> mFirst = new HashMap<>();
  private long mP = 2;
  private long mQ = 3;
  private long mN = 0;

  @Override
  public Z next() {
    mN += 2;
    while (!mFirst.containsKey(mN)) {
      final long r = mPrime.nextPrime(mQ);
      mFirst.putIfAbsent(Functions.GCD.l(mQ - mP, r - mQ), mP);
      mP = mQ;
      mQ = r;
    }
    return Z.valueOf(mFirst.get(mN));
  }
}
