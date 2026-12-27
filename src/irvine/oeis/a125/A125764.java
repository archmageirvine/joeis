package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A125764 Array of partial sums of rows of array in A086271, read by antidiagonals.
 * @author Gregory Morse
 */
public class A125764 extends LambdaTriangle {

  /** Construct the sequence. */
  public A125764() {
    super(1, 1, 1, (r, n) -> {
      final long k = r - n + 1;
      return Functions.TRIANGULAR.z(k - 1).multiply(Functions.TRIANGULAR.z(n)).add(k * n);
    });
  }
}
