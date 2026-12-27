package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174696 Triangle T(n, k) = n!*(1/k)^2*(binomial(n-1, k-1)*binomial(n, k-1))^2 - n! + 1, read by rows.
 * @author Gregory Morse
 */
public class A174696 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174696() {
    super(1, 1, 1, (n, k) -> new Q(Functions.FACTORIAL.z(n)).multiply(new Q(1, k).square()).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(1))).square()).subtract(Functions.FACTORIAL.z(n)).add(1).toZ());
  }
}
