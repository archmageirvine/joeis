package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A319251 Triangle read by rows: T(n,k) is the number of permutations pi of [n] with k descents such that s(pi) avoids the patterns 132, 231, 312, and 321, where s denotes West's stack-sorting map.
 * @author Gregory Morse
 */
public class A319251 extends LambdaTable {

  /** Construct the sequence. */
  public A319251() {
    super(1, 1, r -> new Integer[] {0, r - 1}, (n, k) -> {
      final Q value = new Q(1, n).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).add(1)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).add(Rationals.SINGLETON.sum(1,
        Z.valueOf(n).subtract(2).longValueExact(), i -> Rationals.SINGLETON.sum(1, k, j -> new Q(1,
        Z.valueOf(n).subtract(i).subtract(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(i)
        .subtract(1), Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(i).subtract(1),
        Z.valueOf(j).subtract(1))).multiply(new Q(1, i)).multiply(Functions.BINOMIAL.z(Z.valueOf(i),
        Z.valueOf(k).subtract(j).add(1))).multiply(Functions.BINOMIAL.z(Z.valueOf(i), Z.valueOf(k)
        .subtract(j))))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
