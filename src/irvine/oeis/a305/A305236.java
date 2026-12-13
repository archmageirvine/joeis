package irvine.oeis.a305;

import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A305236 Numbers n such that the multiplicative group of integers modulo n is isomorphic to C_m X C_m, m &gt; 1.
 * @author Gregory Morse
 */
public class A305236 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mOutput = new TreeSet<>(List.of(Z.EIGHT, Z.valueOf(12)));
  private final TreeMap<Z, Z> mPowers = new TreeMap<>();
  private Z mP = Z.THREE;

  @Override
  public Z next() {
    while (true) {
      final Z square = mP.square();
      final boolean newPrime = mPowers.isEmpty() || square.compareTo(mPowers.firstKey()) < 0;
      final Z q = newPrime ? square : mPowers.firstKey();
      // For every base q=p^e, phi(q)+1 exceeds 2*q/3.
      if (!mOutput.isEmpty() && q.square().multiply2().compareTo(mOutput.first().multiply(3)) >= 0) {
        return mOutput.pollFirst();
      }
      final Z p;
      if (newPrime) {
        p = mP;
        mP = mPrime.nextPrime(mP);
      } else {
        p = mPowers.pollFirstEntry().getValue();
      }
      mPowers.put(q.multiply(p), p);
      final Z r = q.subtract(q.divide(p)).add(1);
      if (mPrime.isPrime(r)) {
        final Z value = q.multiply(r);
        mOutput.add(value);
        mOutput.add(value.multiply2());
      }
    }
  }
}
