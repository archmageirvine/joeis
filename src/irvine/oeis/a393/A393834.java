package irvine.oeis.a393;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A393834 A variant of Sierpinski carpet, read by antidiagonals.
 * @author Gregory Morse
 */
public class A393834 extends LambdaArray {

  /** Construct the sequence. */
  public A393834() {
    super(0, 0, 0, 1, (n, k) -> {
      int x = n;
      int y = k;
      boolean bit = true;
      while (x > 0 && y > 0) {
        if (x % 3 == 1 && y % 3 == 1) {
          bit = !bit;
        }
        x /= 3;
        y /= 3;
      }
      return bit ? Z.ONE : Z.ZERO;
    });
  }
}
