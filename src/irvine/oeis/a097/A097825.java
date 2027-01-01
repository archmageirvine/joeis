package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A097825 Triangle of permutations of [1..n] made by alternatively reversing terms counted from the left and right. (See comment.).
 * @author Gregory Morse
 */
public class A097825 extends LambdaTriangle {

  static Z term(final long n, final long k) {
    // Undo the final reversal, then follow this position back to the identity.
    long pos = n + 1 - k;
    for (long j = n - 1; j >= 2; --j) {
      if ((j & 1) == 0) {
        if (pos > n - j) {
          pos = 2 * n - j + 1 - pos;
        }
      } else if (pos <= j) {
        pos = j + 1 - pos;
      }
    }
    return Z.valueOf(pos);
  }

  /** Construct the sequence. */
  public A097825() {
    super(1, 1, 1, A097825::term);
  }
}
