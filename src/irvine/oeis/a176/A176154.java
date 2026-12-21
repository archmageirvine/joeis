package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176154 Triangle T(n,k) = Sum_{j=0..k} Stirling1(n, n-j)*binomial(n,j) + Sum_{j=0..n-k} Stirling1(n, n-j)*binomial(n,j), read by rows.
 * @author Gregory Morse
 */
public class A176154 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176154() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, k, j -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(n).subtract(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j)))).add(Integers.SINGLETON.sum(0,
        Z.valueOf(n).subtract(k).longValueExact(), j -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(n)
        .subtract(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))))));
  }
}
