package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A120350 Refactorable numbers k such that the number of odd divisors and the number of even divisors of k are both divisors of k.
 * @author Gregory Morse
 */
public class A120350 extends Sequence1 {

  private long mK = 0;

  protected long candidate(final long k) {
    return 2 * k;
  }

  protected boolean accept(final long oddCount) {
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      final long n = candidate(++mK);
      final int e = Long.numberOfTrailingZeros(n);
      final long r = Functions.SIGMA0.l(n >> e);
      // The even and total divisor counts are e*r and (e+1)*r.
      if (accept(r) && n % (e * r) == 0 && n % ((e + 1) * r) == 0) {
        return Z.valueOf(n);
      }
    }
  }
}
