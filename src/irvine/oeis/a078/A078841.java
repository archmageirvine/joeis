package irvine.oeis.a078;

import java.util.Map;
import java.util.TreeMap;

import irvine.factor.prime.Fast;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A078841 Main diagonal of the table of k-almost primes (A078840): a(n) = (n+1)-st integer that is an n-almost prime.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A078841 extends Sequence0 {

  private final Fast mPrime = new Fast();
  private final TreeMap<Q, Z> mCandidates = new TreeMap<>();
  private int mN = -1;

  @Override
  public Z next() {
    // Dividing n-almost primes by 2^n gives products of at most n odd primes scaled by 1/2 each.
    // The first n+1 unrestricted products use at most n factors: 1, 3/2, ..., (3/2)^n already qualify.
    if (++mN == 0) {
      mCandidates.put(new Q(3, 2), Z.THREE);
      return Z.ONE;
    }
    final Map.Entry<Q, Z> e = mCandidates.pollFirstEntry();
    final Q value = e.getKey();
    final Z p = e.getValue();
    final Z q = mPrime.nextPrime(p);
    // Either repeat the largest prime or advance it. Each sorted factor list has a unique parent.
    mCandidates.put(value.multiply(p).divide(2), p);
    mCandidates.put(value.divide(p).multiply(q), q);
    return value.num().shiftLeft(mN).divide(value.den());
  }
}
