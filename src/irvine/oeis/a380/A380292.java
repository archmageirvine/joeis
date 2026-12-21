package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A380292 Lagged Fibonacci Generator: a(n) = (100003 - 200003*n + 300007*n^3) mod 10^6 for n &lt;= 55, a(n) = (a(n-24) + a(n-55)) mod 10^6.
 * @author Gregory Morse
 */
public class A380292 extends Sequence1 {

  private static final int MODULUS = 1000000;
  private static final int LAG = 24;
  private final int[] mTerms = new int[55];
  private long mN;

  @Override
  public Z next() {
    final int k = (int) (mN % mTerms.length);
    final long n = ++mN;
    final int term;
    if (n <= mTerms.length) {
      term = (int) Math.floorMod(100003 - 200003 * n + 300007 * n * n * n, (long) MODULUS);
    } else {
      term = (mTerms[k] + mTerms[(k + mTerms.length - LAG) % mTerms.length]) % MODULUS;
    }
    mTerms[k] = term;
    return Z.valueOf(term);
  }

  /** Construct the sequence. */
  public A380292() {
    super();
  }
}
