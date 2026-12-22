package irvine.oeis.a352;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A352880 Triangle read by rows: T(n,k) = number of vertices of degree k in an origami flip graph OFG(A2n).
 * @author Gregory Morse
 */
public class A352880 extends LambdaTable {

  /** Construct the sequence. */
  public A352880() {
    super(2, 2, r -> new Integer[] {r + 2, 2 * r}, (n, k) -> {
      final Q value = new Q(Z.valueOf(4).multiply(n), Z.valueOf(n).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n)
        .add(1), Z.valueOf(k).subtract(n).subtract(1))).multiply(Functions.BINOMIAL.z(Z.valueOf(n)
        .subtract(2), Z.valueOf(k).subtract(n).subtract(2)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
