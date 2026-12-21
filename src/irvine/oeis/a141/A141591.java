package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A141591 Triangle, read by rows, T(n, k) = 2*A123125(n-1, k), for n &gt;= 2, otherwise T(n, 0) = T(n, n) = -1, with T(0, 0) = T(1, 0) = 1.
 * @author Gregory Morse
 */
public class A141591 extends LambdaTriangle {

  /** Construct the sequence. */
  public A141591() {
    super(0, (n, k) -> {
      if (k == 0 || k == n) {
        return n <= 1 && k == 0 ? Z.ONE : Z.NEG_ONE;
      }
      return Functions.EULERIAN1.z(n - 1, k - 1).multiply2();
    });
  }
}
