package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A269158 Square array A(row,col) = F(row,(2*col)-1), where F(0,q) = F(1,q) = 0, F(2p,q) = F(p,q) XOR A003188(q), F(2p+1,q) = F(q mod 2p+1, 2p+1) XOR (2p+1 AND q). Array is read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A269158 extends LambdaTriangle {

  /**
   * Dyadic recursion with an odd second argument.
   * @param p first argument
   * @param q odd second argument
   * @return value of F
   */
  public static long f(final long p, final long q) {
    long a = p;
    long b = q;
    long res = 0;
    while (a > 1) {
      if ((a & 1) == 0) {
        res ^= b ^ (b >>> 1);
        a >>>= 1;
      } else {
        res ^= a & b;
        final long r = b % a;
        b = a;
        a = r;
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A269158() {
    super(1, (n, k) -> Z.valueOf(f(k + 1L, 2L * (n - k) + 1)));
  }
}
