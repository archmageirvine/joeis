package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A385189 Intersection of A055932 and A002378.
 * @author Gregory Morse
 */
public class A385189 extends Sequence1 {

  // Finite search range from A385189 (Clements, Appendix A; Heinz's Maple program).
  private static final int LIMIT = 640000;
  private long mN = 0;

  private boolean isPrimorialKernel(long m) {
    for (long p = 2; m > 1; p = Functions.NEXT_PRIME.l(p)) {
      if (m % p != 0) {
        return false;
      }
      do {
        m /= p;
      } while (m % p == 0);
    }
    return true;
  }

  @Override
  public Z next() {
    while (mN < LIMIT) {
      ++mN;
      final long n = mN * (mN + 1);
      if (isPrimorialKernel(n)) {
        return Z.valueOf(n);
      }
    }
    return null;
  }
}
