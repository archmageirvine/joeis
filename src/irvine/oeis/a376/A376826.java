package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A376826 Array read by antidiagonals: T(n,k) = n! * [x^n] exp(2*x + (k/2)*x^2), n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A376826 extends LambdaArray {

  /** Construct the sequence. */
  public A376826() {
    super(0, A376826::term);
  }

  private static Z term(final int n, final int k) {
    Z previous = Z.ONE;
    Z current = Z.TWO;
    for (int j = 1; j < n; ++j) {
      final Z next = current.multiply2().add(previous.multiply((long) j * k));
      previous = current;
      current = next;
    }
    return n == 0 ? previous : current;
  }
}
