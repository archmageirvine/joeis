package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087921 Numbers k such that the interval [prime(prime(prime(k))) ... prime(prime(prime(k+1)))] contains no twin prime pair.
 * @author Sean A. Irvine
 */
public class A087921 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final long r = Functions.PRIME.l(++mN);
      final Z p = Functions.PRIME.z(Functions.PRIME.l(r));
      final Z q = Functions.PRIME.z(Functions.PRIME.l(Functions.NEXT_PRIME.l(r)));
      boolean ok = true;
      for (Z s = p; s.compareTo(q) < 0; s = Functions.NEXT_PRIME.z(s)) {
        if (s.add(2).isProbablePrime()) {
          ok = false;
          break;
        }
      }
      if (ok) {
        return Z.valueOf(mN);
      }
    }
  }
}
