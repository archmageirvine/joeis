package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A382776 Triangle read by rows: T(n,k) is the number of ways to place 2*n rooks on a (n+k) X (2*n-k) board so that there is at least one rook in every column and row and so that each rook is defended by another.
 * @author Gregory Morse
 */
public class A382776 extends LambdaTriangle {

  /** Construct the sequence. */
  public A382776() {
    super(0, (n, k) -> Functions.FALLING_FACTORIAL.z(2L * n - k, n)
      .multiply(Functions.FALLING_FACTORIAL.z(n + k, n)).shiftRight(n));
  }
}
