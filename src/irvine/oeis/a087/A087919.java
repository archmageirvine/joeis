package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087919 Indices for which there is at least one twin prime pair between two consecutive prime-indexed primes.
 * @author Sean A. Irvine
 */
public class A087919 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final long r = Functions.PRIME.l(++mN);
      final Z p = Functions.PRIME.z(r);
      final Z q = Functions.PRIME.z(Functions.NEXT_PRIME.l(r));
      for (Z s = p; s.compareTo(q) < 0; s = Functions.NEXT_PRIME.z(s)) {
        if (s.add(2).isProbablePrime()) {
          return Z.valueOf(mN);
        }
      }
    }
  }
}
