package irvine.oeis.a247;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A247245 Least multiple of n that is the sum of 2 successive primes.
 * @author Gregory Morse
 */
public class A247245 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    ++mN;
    if (mN == 1 || mN == 5) {
      return Z.FIVE;
    }
    final Z step = Z.valueOf(mN).multiply((mN & 1) == 0 ? 1 : 2);
    for (Z m = step; true; m = m.add(step)) {
      if (m.compareTo(Z.valueOf(8)) < 0) {
        continue;
      }
      final Z p = Functions.NEXT_PRIME.z(m.divide2());
      if (p.add(Functions.PREV_PRIME.z(p)).equals(m)) {
        return m;
      }
    }
  }
}
