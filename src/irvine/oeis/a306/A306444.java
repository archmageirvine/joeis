package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A306444 A(n,k) = binomial((2*k+1)*n+2, k*n+1)/((2*k+1)*n+2), square array A(n,k) read by antidiagonals, for n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A306444 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A306444() {
    super(0, 0, 0, -1, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(2).multiply(k).add(1).multiply(n).add(2), Z.valueOf(k).multiply(n).add(1)), Z.valueOf(2).multiply(k).add(1).multiply(n).add(2)).toZ());
  }
}
