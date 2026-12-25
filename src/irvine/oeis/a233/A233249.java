package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A233249 a(1)=0; for k &gt;= 1, let prime(k) map to 10...0 with k-1 zeros and let prime(k)*prime(m) map to the concatenation in binary of 2^(k-1) and 2^(m-1). For n &gt;= 2, let the prime power factorization of n be mapped to r(n). a(n) is the term in A114994 which is c-equivalent to r(n) (see there our comment).
 * @author Gregory Morse
 */
public class A233249 extends HeinzWords {

  /** Construct the sequence. */
  public A233249() {
    super(A233249::encode);
  }

  private static Z encode(final int[] p) {
    long prefix = 0;
    Z result = Z.ZERO;
    for (int k = p.length - 1; k >= 0; --k) {
      prefix += p[k];
      result = result.setBit(Math.toIntExact(prefix - 1));
    }
    return result;
  }
}
