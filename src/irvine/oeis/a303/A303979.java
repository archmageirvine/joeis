package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.a051.A051168;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A303979 Triangle read by rows: T(n,k) is the number of cyclic unimodal permutations of length n with a peak at position k.
 * @author Gregory Morse
 */
public class A303979 extends LambdaTriangle {

  private static final A051168 WORDS = new A051168();

  /** Construct the sequence. */
  public A303979() {
    super(1, 1, 1, A303979::peak);
  }

  static Z peak(final int n, final int k) {
    Z sum = Z.ZERO;
    if (n > 2) {
      for (int j = 1; j < k; ++j) {
        sum = sum.signedAdd(((k + j) & 1) != 0, WORDS.t(n, j));
        if ((n & 1) == 0 && ((n - j) & 3) == 2) {
          sum = sum.signedAdd((k & 1) != 0, WORDS.t(n / 2, j / 2));
        }
      }
    }
    return sum;
  }
}
