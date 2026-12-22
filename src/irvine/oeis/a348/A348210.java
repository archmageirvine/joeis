package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A348210 Varma's Kosta numbers of semi-standard tableaux: array A(n&gt;=2, k&gt;=0) read by rising antidiagonals.
 * @author Gregory Morse
 */
public class A348210 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A348210() {
    super(2, 2, 0, 1, (n, k) -> {
      final Q value = new Q(-1, 2).multiply(Integers.SINGLETON.sum(0, new Q(Z.valueOf(n).subtract(1),
        2).floor().longValueExact(), j -> Z.NEG_ONE.pow(j).multiply(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(Z.valueOf(2).multiply(j))
        .multiply(k).add(n).subtract(j).subtract(2), Z.valueOf(n).subtract(3)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
