package irvine.oeis.a188;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002182;

/**
 * A188591 Records of A188550.
 * @author Georg Fischer
 */
public class A188591 extends Sequence1 {

  // At n = 2m+2, k = 2 gives tau(m). Conversely put N = n-k.
  // If gcd(N,k) = g > 1, all counted divisors are multiples of g,
  // giving at most tau(N/g). If N is even and k odd, complementary
  // divisors must be 1 mod k, so cannot occur in consecutive pairs
  // x, 2x; this gives at most tau(N/2). For odd N, replace any prime
  // factor >= 5 (all copies) by 2, preserving tau and at least halving N.
  // For N = 3^e, e >= 2, use 2^e; for N = 3 only d = 3 is possible.
  // Thus the running maximum is max{tau(m) : m <= (n-2)/2}.
  private final A002182 mRecords = new A002182();

  @Override
  public Z next() {
    return Functions.SIGMA0.z(mRecords.next());
  }
}
