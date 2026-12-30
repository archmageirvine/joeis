package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A157937 Numbers k divisible by the least prime &gt;= sqrt(k) which are not in A001248 (primes squared).
 * @author Gregory Morse
 */
public class A157937 extends Sequence1 {

  private long mP = 2;
  private long mK = 1;

  @Override
  public Z next() {
    while (++mK >= mP) {
      final long prev = mP;
      mP = Functions.NEXT_PRIME.l(mP);
      mK = Math.multiplyExact(prev, prev) / mP;
    }
    return Z.valueOf(mP).multiply(mK);
  }
}
