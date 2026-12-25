package irvine.oeis.a298;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A298597 Number T(n,k) of times the value k appears on the parking functions of length n and such that if we replace that value k with k+1 we don't get a parking function.
 * @author Gregory Morse
 */
public class A298597 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A298597() {
    super(1, 1, 1, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1)).multiply(n)).multiply(new Q(Z.valueOf(k)).pow(Z.valueOf(k).subtract(2).longValueExact())).multiply(new Q(Z.valueOf(n).add(1).subtract(k)).pow(Z.valueOf(n).subtract(1).subtract(k).longValueExact())).toZ());
  }
}
