package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A091958 Triangle read by rows: T(n,k)=number of ordered trees with n edges and k branch nodes at odd height.
 * @author Gregory Morse
 */
public class A091958 extends LambdaTable {

  /** Construct the sequence. */
  public A091958() {
    super(0, 0, r -> new Integer[] {0, Math.floorDiv(r, 3)}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k)).multiply(Integers.SINGLETON.sum(0,
        new Q(n, 3).floor().subtract(k).longValueExact(), j -> Z.NEG_ONE.pow(j)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1).subtract(k), Z.valueOf(j)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(Z.valueOf(3).multiply(k))
        .subtract(Z.valueOf(3).multiply(j)), Z.valueOf(n))))), Z.valueOf(n).add(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
