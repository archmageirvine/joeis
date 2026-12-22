package irvine.oeis.a152;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A152462 Triangle read by rows: T(n,k) = (-1)^k * (F(k+1)*F(n-k+1) - F(k)*F(k-1)) for n &gt;= 0 and 0 &lt;= k &lt;= n, where F(n) = A000045(n) is the Fibonacci sequence (with F(-1) = 1).
 * @author Gregory Morse
 */
public class A152462 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A152462() {
    super(0, 0, 0, (n, k) ->
      Z.NEG_ONE.pow(k).multiply(Functions.FIBONACCI.z(Z.valueOf(k).add(1))
        .multiply(Functions.FIBONACCI.z(Z.valueOf(n).subtract(k).add(1)))
        .subtract(Functions.FIBONACCI.z(k).multiply(Functions.FIBONACCI.z(Z.valueOf(k).subtract(1))))));
  }
}
