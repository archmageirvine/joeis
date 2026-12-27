package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A381886 Triangle read by rows: T(n, k) = Sum_{j=1..floor(log[k](n))} floor(n / k^j) if k &gt;= 2, T(n, 1) = n, T(n, 0) = 0^n.
 * @author Gregory Morse
 */
public class A381886 extends LambdaTriangle {

  /** Construct the sequence. */
  public A381886() {
    super(0, (n, k) -> {
      if (k < 2) {
        return k == 1 ? Z.valueOf(n) : Z.ZERO.pow(n);
      }
      long sum = 0;
      for (int j = n / k; j > 0; j /= k) {
        sum += j;
      }
      return Z.valueOf(sum);
    });
  }
}
