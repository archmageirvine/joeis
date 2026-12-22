package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A108263 Triangle read by rows: T(n,k) is the number of short bushes with n edges and k branchnodes (i.e., nodes of outdegree at least two). A short bush is an ordered tree with no nodes of outdegree 1.
 * @author Gregory Morse
 */
public class A108263 extends LambdaTable {

  /** Construct the sequence. */
  public A108263() {
    super(0, 0, r -> new Integer[] {0, -Math.floorDiv(-(r - 1), 2)}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).subtract(1), Z.valueOf(n).subtract(Z.valueOf(2)
        .multiply(k))).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))), Z.valueOf(n)
        .subtract(k).add(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
