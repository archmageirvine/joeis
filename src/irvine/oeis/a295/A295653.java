package irvine.oeis.a295;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A295653 Square array T(n, k), n &gt;= 0, k &gt;= 0, read by antidiagonals upwards: T(n, k) = the (k+1)-th nonnegative number m such that n AND m = 0 (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A295653 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A295653() {
    super(0, 0, 0, 1, (n, k) -> {
      long t = 0;
      int bits = k;
      for (long b = 1; bits != 0; b <<= 1) {
        if ((n & b) == 0) {
          if ((bits & 1) != 0) {
            t |= b;
          }
          bits >>>= 1;
        }
      }
      return Z.valueOf(t);
    });
  }
}
