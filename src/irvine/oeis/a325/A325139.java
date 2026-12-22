package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A325139 Triangle T(n, k) = [t^n] Gamma(n + k + m + t)/Gamma(k + m + t) for m = 2 and 0 &lt;= k &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A325139 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A325139() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        j -> Functions.BINOMIAL.z(Z.valueOf(j).add(k), Z.valueOf(k)).multiply(Z.valueOf(k).add(2).pow(j))
        .multiply(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(j).add(k)).abs())));
  }
}
