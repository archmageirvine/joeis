package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A125231 Triangle read by rows: T(n,k) = ceiling((k+1)/2)*binomial(n,k) (0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A125231 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A125231() {
    super(0, 0, 0, (n, k) ->
      new Q(Z.valueOf(k).add(1), 2).ceiling().multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
