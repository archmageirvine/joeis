package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A320280 Triangle T(n, k) = Sum_{i=1..n} Stirling2(n,i) * abs(Stirling1(i-1,k-1)), n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A320280 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A320280() {
    super(1, 1, 1, (n, k) ->
      Integers.SINGLETON.sum(1, n, j -> Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(j))
        .multiply(Functions.STIRLING1.z(Z.valueOf(j).subtract(1), Z.valueOf(k).subtract(1)).abs())));
  }
}
