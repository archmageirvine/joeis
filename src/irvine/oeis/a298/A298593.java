package irvine.oeis.a298;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A298593 Triangle read by rows: T(n,k) = number of times the value k appears on the parking functions of length n.
 * @author Gregory Morse
 */
public class A298593 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A298593() {
    super(1, 1, 1, (n, k) -> new Q(Z.valueOf(n)).multiply(Rationals.SINGLETON.sum(k, n, j -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(j).subtract(1))).multiply(new Q(Z.valueOf(j)).pow(Z.valueOf(j).subtract(2).longValueExact())).multiply(new Q(Z.valueOf(n).add(1).subtract(j)).pow(Z.valueOf(n).subtract(1).subtract(j).longValueExact())))).toZ());
  }
}
