package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A256215 Triangle read by rows: T(n,k) = (n-1)!*n^(k-1)*binomial(n,k)/(k-1)!.
 * @author Gregory Morse
 */
public class A256215 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A256215() {
    super(1, 1, 1, (n, k) -> new Q(Functions.FACTORIAL.z(Z.valueOf(n).subtract(1)).multiply(Z.valueOf(n).pow(Z.valueOf(k).subtract(1))).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))), Functions.FACTORIAL.z(Z.valueOf(k).subtract(1))).toZ());
  }
}
