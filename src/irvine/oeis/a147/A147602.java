package irvine.oeis.a147;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A147602 Irregular triangle read by rows: T(n, k) is the coefficient of x^k in x^n * p_n(x) * p_n(1/x) for n &gt;= 0, 0 &lt;= k &lt;= 2*n, where p_0(x) = 1, p_1(x) = x - 1, p_2(x) = x^2 - x - 1, and p_n(x) = x^n - x^(n-1) - x^(n-2) + x^2 - 1 for n &gt;= 3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A147602 extends LambdaTable {

  /** Construct the sequence. */
  public A147602() {
    super(0, 0, n -> new Integer[] {0, 2 * n}, A147602::coefficient);
  }

  private static Z coefficient(final int n, final int k) {
    final int[] degrees;
    final int[] coefficients;
    switch (n) {
      case 0:
        return Z.ONE;
      case 1:
        degrees = new int[] {1, 0};
        coefficients = new int[] {1, -1};
        break;
      case 2:
        degrees = new int[] {2, 1, 0};
        coefficients = new int[] {1, -1, -1};
        break;
      default:
        degrees = new int[] {n, n - 1, n - 2, 2, 0};
        coefficients = new int[] {1, -1, -1, 1, -1};
        break;
    }
    // Overlapping degrees are intentional: multiplying the summands
    // also accounts for the cancellations in p_3 and p_4.
    int sum = 0;
    for (int i = 0; i < degrees.length; ++i) {
      for (int j = 0; j < degrees.length; ++j) {
        if (degrees[i] - degrees[j] == k - n) {
          sum += coefficients[i] * coefficients[j];
        }
      }
    }
    return Z.valueOf(sum);
  }
}
