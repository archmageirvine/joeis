package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A241578 Square array read by antidiagonals upwards: T(n,k) = Sum_{j=1..k} n^(k-j)*Stirling_2(k,j) (n &gt;= 0, k &gt;= 1).
 * @author Gregory Morse
 */
public class A241578 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A241578() {
    super(0, 0, 1, 1, (n, k) -> Rationals.SINGLETON.sum(1, k, j -> new Q(Z.valueOf(n)).pow(Z.valueOf(k).subtract(j).longValueExact()).multiply(Functions.STIRLING2.z(Z.valueOf(k), Z.valueOf(j)))).toZ());
  }
}
