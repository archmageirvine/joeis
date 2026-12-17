package irvine.oeis.a402;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A402912 Triangle read by rows: T(n,m) is the number of n-bit primes p of the form 2^i +- 2^j + 1 with i &gt; j &gt;= 2 such that p == 1 (mod 2^m), for n &gt;= 3 and 2 &lt;= m &lt;= n-1.
 * @author Sean A. Irvine
 */
public class A402912 extends Sequence3 {

  private int mN = 3;
  private int mM = 2;

  private int compute(final int n, final int m) {
    final Set<Z> primes = new HashSet<>();
    final Z lower = Z.ONE.shiftLeft(n - 1);
    final Z upper = lower.multiply2();
    final Z modulus = Z.ONE.shiftLeft(m);

    for (int i = 2; i <= n + 1; ++i) {
      final Z powI = Z.ONE.shiftLeft(i);
      for (int j = 2; j < i; ++j) {
        final Z powJ = Z.ONE.shiftLeft(j);
        for (final int s : new int[] {1, -1}) {
          final Z q = powI.add(powJ.multiply(s)).add(1);
          if (q.compareTo(Z.TWO) > 0
            && q.compareTo(lower) >= 0
            && q.compareTo(upper) < 0
            && q.subtract(1).mod(modulus).isZero()
            && q.isProbablePrime()) {
            primes.add(q);
          }
        }
      }
    }
    return primes.size();
  }

  @Override
  public Z next() {
    if (mM >= mN) {
      ++mN;
      mM = 2;
    }
    return Z.valueOf(compute(mN, mM++));
  }
}
