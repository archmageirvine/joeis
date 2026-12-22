package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A226513 Array read by antidiagonals: T(n,k) = number of barred preferential arrangements of k things with n bars (k &gt;=0, n &gt;= 0).
 * @author Gregory Morse
 */
public class A226513 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A226513() {
    super(0, 0, 0, 1, (n, k) ->
      Integers.SINGLETON.sum(0, k, i -> Functions.STIRLING2.z(Z.valueOf(k), Z.valueOf(i))
        .multiply(Functions.FACTORIAL.z(i)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(i),
        Z.valueOf(i)))));
  }
}
