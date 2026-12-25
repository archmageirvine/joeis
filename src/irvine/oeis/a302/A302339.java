package irvine.oeis.a302;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A302339 Triangle read by rows: T(n,k) = number of linear operators T on an n-dimensional vector space over GF(2) such that U is invariant under T for some given k-dimensional subspace U.
 * @author Gregory Morse
 */
public class A302339 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A302339() {
    super(0, 0, 0, (n, k) -> new Q(Z.valueOf(2).pow(Z.valueOf(k).pow(2))).multiply(new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k).multiply(n).longValueExact())).toZ());
  }
}
