package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A244489 Triangle read by rows: T(n,k) = Sum_{j=k..n} binomial(n,j)*Stirling_2(j,k)*Bell(n-j), where Bell(n) = A000110(n), for n &gt;= 1, 0 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A244489 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A244489() {
    super(1, 1, 0, (n, k) ->
      Integers.SINGLETON.sum(k, n, j -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))
        .multiply(Functions.STIRLING2.z(Z.valueOf(j), Z.valueOf(k)))
        .multiply(Functions.BELL.z(Z.valueOf(n).subtract(j)))));
  }
}
