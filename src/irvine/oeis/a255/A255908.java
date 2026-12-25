package irvine.oeis.a255;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A255908 Triangle read by rows: T(n,L) = number of rho-labeled graphs with n edges whose labeling is bipartite with boundary value L.
 * @author Gregory Morse
 */
public class A255908 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A255908() {
    super(1, 1, 0, (n, l) -> new Q(Z.ONE.shiftLeft(n).multiply(Functions.FACTORIAL.z(l))).multiply(new Q(Z.valueOf(l).add(1)).pow(Z.valueOf(n).subtract(l).longValueExact())).toZ());
  }
}
