package irvine.oeis.a273;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A273673 Square array A(n,k) = (n / prime(1+A084558(k))^e) * prime(1+A084558(k)-A099563(k))^e, where e = A249344((1+A084558(k)), n) = the exponent of the largest power of prime(1+A084558(k)) which divides n. Array is read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
 * @author Gregory Morse
 */
public class A273673 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A273673() {
    super(1, (n, k) -> reduce(n, k, false));
  }

  /**
   * Move prime exponents according to the leading factorial digits.
   * @param n number to reduce
   * @param k factorial-base code
   * @param full use all digits instead of only the leading digit
   * @return reduced number
   */
  public static Z reduce(long n, long k, final boolean full) {
    long f = 1;
    int j = 1;
    while (f * (j + 1) <= k) {
      f *= ++j;
    }
    while (k > 0) {
      final long p = Functions.PRIME.l(j + 1);
      final long q = Functions.PRIME.l(j + 1 - k / f);
      if (p != q) {
        while (n % p == 0) {
          n = n / p * q;
        }
      }
      if (!full) {
        break;
      }
      k %= f;
      f /= j--;
    }
    return Z.valueOf(n);
  }
}
