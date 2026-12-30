package irvine.oeis.a345;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A345197 Concatenation of square matrices A(n), each read by rows, where A(n)(k,i) is the number of compositions of n of length k with alternating sum i, where 1 &lt;= k &lt;= n, and i ranges from -n + 2 to n in steps of 2.
 * @author Gregory Morse
 */
public class A345197 extends Sequence0 {

  private int mN = 0;
  private int mLength = 0;
  private int mSum = 0;

  /**
   * Count compositions of a given total with a specified number of positive parts.
   * @param n total
   * @param k number of parts
   * @return count
   */
  public static Z compositions(final int n, final int k) {
    return k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : n < k ? Z.ZERO : Binomial.binomial(n - 1, k - 1);
  }

  /**
   * Count compositions with a given sum in the odd positions.
   * @param n total
   * @param length number of parts
   * @param sum total in odd positions
   * @return count
   */
  public static Z count(final int n, final int length, final int sum) {
    return compositions(sum, (length + 1) / 2).multiply(compositions(n - sum, length / 2));
  }

  @Override
  public Z next() {
    if (++mSum > mN) {
      mSum = 1;
      if (++mLength > mN) {
        ++mN;
        mLength = 1;
      }
    }
    return count(mN, mLength, mSum);
  }
}
