package irvine.oeis.a250;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A250104 Triangle read by rows: T(n,k) = number of partitions of n with k circular successions (n&gt;=0, 0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A250104 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A250104() {
    super(0, 0, 0, (n, k) -> n == 0 && k == 0 ? Z.ZERO : n == 1 && k == 0 ? Z.ONE : n == 1 && k == 1 ? Z.ZERO : Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.NEG_ONE.pow(Z.valueOf(n).subtract(k)).add(Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(k).longValueExact(), j -> Z.NEG_ONE.pow(Z.valueOf(j).subtract(1)).multiply(Functions.BELL.z(Z.valueOf(n).subtract(k).subtract(j)))))));
  }
}
