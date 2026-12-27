package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A114476 Triangle read by rows: inverse of triangle in A061554 with signs in each column +,+,-,-,+,+,-,-,...
 * @author Gregory Morse
 */
public class A114476 extends Inverse {

  /** Construct the sequence. */
  public A114476() {
    super(0, new LambdaTriangle(0, (n, k) -> Functions.BINOMIAL.z(n, (n - k) / 2).multiply(((n - k) & 2) == 0 ? 1 : -1)) { });
  }
}
