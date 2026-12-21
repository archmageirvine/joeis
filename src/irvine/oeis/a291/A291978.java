package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A291978 Triangle read by rows, T(n, k) = (-1)^(n-k)*n!*[t^k]([x^n] exp(x*t)/(1 + log(1+x))) for 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A291978 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A291978() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(n).subtract(k)).multiply(Integers.SINGLETON.sum(0,
        Z.valueOf(n).subtract(k).longValueExact(), j -> Functions.FACTORIAL.z(j)
        .multiply(Functions.STIRLING1.z(Z.valueOf(n).subtract(k), Z.valueOf(j)).abs()))));
  }
}
