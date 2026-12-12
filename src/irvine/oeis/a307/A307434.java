package irvine.oeis.a307;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A307434 a(n) is the smallest k such that the p-rank of (Z/kZ)* is 2, where p = prime(n) and (Z/kZ)* is the multiplicative group of integers modulo n.
 * @author Gregory Morse
 */
public class A307434 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mP = Z.ONE;

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    if (Z.TWO.equals(mP)) {
      return Z.EIGHT;
    }
    final Z step = mP.multiply2();
    Z q = step.add(1);
    while (!mPrime.isPrime(q)) {
      q = q.add(step);
    }
    final Z first = q;
    final Z bound = mP.square();
    do {
      q = q.add(step);
    } while (q.compareTo(bound) < 0 && !mPrime.isPrime(q));
    return first.multiply(q.min(bound));
  }
}
