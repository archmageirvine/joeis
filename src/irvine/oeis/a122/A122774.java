package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A122774 Triangle of bifactorial numbers, n B m = (2(n-m)-1)!! (2(n-1))!! / (2(n-m))!!, read by rows.
 * @author Gregory Morse
 */
public class A122774 extends LambdaTriangle {

  /** Construct the sequence. */
  public A122774() {
    super(1, 1, 1, (n, k) -> {
      final int j = n - k;
      return Functions.FALLING_FACTORIAL.z(2 * j, j).shiftRight(j)
        .multiply(Functions.FALLING_FACTORIAL.z(n - 1, k - 1)).shiftLeft(k - 1);
    });
  }
}
