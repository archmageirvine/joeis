package irvine.oeis.a298;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A298594 Triangle read by rows: T(n,k) = number of parking functions a of length n such that a(1) = k and if we replace a(1) = k with k+1 we don't get a parking function.
 * @author Gregory Morse
 */
public class A298594 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A298594() {
    super(1, 1, 1, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1))).multiply(new Q(Z.valueOf(k)).pow(Z.valueOf(k).subtract(2).longValueExact())).multiply(new Q(Z.valueOf(n).add(1).subtract(k)).pow(Z.valueOf(n).subtract(1).subtract(k).longValueExact())).toZ());
  }
}
