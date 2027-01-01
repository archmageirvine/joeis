package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A153490 Sierpinski carpet, read by antidiagonals.
 * @author Gregory Morse
 */
public class A153490 extends LambdaArray {

  /** Construct the sequence. */
  public A153490() {
    super(1, 0, 0, 1, (n, k) -> {
      int x = n;
      int y = k;
      while (x > 0 && y > 0) {
        if (x % 3 == 1 && y % 3 == 1) {
          return Z.ZERO;
        }
        x /= 3;
        y /= 3;
      }
      return Z.ONE;
    });
  }
}
