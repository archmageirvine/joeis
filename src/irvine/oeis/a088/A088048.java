package irvine.oeis.a088;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A088048 Let S(k) be the set of absolute differences of pairs of primes &lt;= k. a(n) is the least k such that S(k) contains all residues mod prime(n).
 * @author Sean A. Irvine
 */
public class A088048 extends A000040 {

  @Override
  public Z next() {
    final long p = super.next().longValueExact();
    final HashSet<Long> residues = new HashSet<>();
    long q = 1;
    while (residues.size() != p) {
      q = mPrime.nextPrime(q);
      for (long r = 2; r < q; r = mPrime.nextPrime(r)) {
        residues.add((q - r) % p);
      }
    }
    return Z.valueOf(q);
  }
}
