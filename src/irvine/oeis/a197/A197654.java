package irvine.oeis.a197;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A197654 Triangle by rows T(n,k), showing the number of meanders with length 5(n+1) and containing 5(k+1) L's and 5(n-k) R's, where L's and R's denote arcs of equal length and a central angle of 72 degrees which are positively or negatively oriented.
 * @author Gregory Morse
 */
public class A197654 extends LambdaTable {

  /** Construct the sequence. */
  public A197654() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Z.valueOf(k).pow(4).add(Z.valueOf(k).pow(3).multiply(2).multiply(Z.valueOf(1).subtract(n)))
        .add(Z.valueOf(k).pow(2).multiply(2).multiply(Z.valueOf(2).add(n).add(Z.valueOf(n).pow(2)
        .multiply(2)))).add(Z.valueOf(3).add(n).subtract(Z.valueOf(n).pow(2)).subtract(Z.valueOf(n)
        .pow(3).multiply(3)).multiply(k)).add(Z.valueOf(n).pow(4)).add(Z.valueOf(n).pow(3))
        .add(Z.valueOf(n).pow(2)).add(n).add(1).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))
        .pow(5)), Z.valueOf(1).add(k).pow(4));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
