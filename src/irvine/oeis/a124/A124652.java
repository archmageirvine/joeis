package irvine.oeis.a124;

import java.util.HashSet;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A124652 a(1)=1. a(n) = smallest positive integer not occurring earlier in the sequence such that every positive integer &lt;= and coprime to (sum{k=1 to n-1} a(k)) is also coprime to a(n).
 * @author Gregory Morse
 */
public class A124652 extends Sequence1 {

  private final HashSet<Z> mUsed = new HashSet<>();
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    if (mSum.isZero()) {
      mUsed.add(Z.ONE);
      mSum = Z.ONE;
      return Z.ONE;
    }
    // Below the next prime after the sum, only prime factors of the sum are allowed.
    final Z[] primes = Jaguar.factor(mSum).toZArray();
    final TreeSet<Z> candidates = new TreeSet<>();
    candidates.add(Functions.NEXT_PRIME.z(mSum));
    candidates.add(Z.ONE);
    while (true) {
      final Z k = candidates.pollFirst();
      if (mUsed.add(k)) {
        mSum = mSum.add(k);
        return k;
      }
      for (final Z p : primes) {
        candidates.add(k.multiply(p));
      }
    }
  }
}
