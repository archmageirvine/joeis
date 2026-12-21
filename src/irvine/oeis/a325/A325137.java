package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A325137 Triangle T(n, k) = [x^n] (n + k + x)!/(k + x)! for 0 &lt;= k &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A325137 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A325137() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        j -> Functions.BINOMIAL.z(Z.valueOf(j).add(k), Z.valueOf(k)).multiply(Z.valueOf(k).add(1).pow(j))
        .multiply(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(j).add(k)).abs())));
  }
}
