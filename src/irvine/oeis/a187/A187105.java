package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A187105 Triangle T(n,k) read by rows: number of height-2-restricted finite functions.
 * @author Gregory Morse
 */
public class A187105 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A187105() {
    super(1, 0, 1, (n, k) -> (Z.valueOf(k).equals(Z.valueOf(n).add(1)) ? new Q(Z.ONE) : Rationals.SINGLETON.sum(0, Z.valueOf(n).add(1).subtract(k).longValueExact(), j -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(1).subtract(k), Z.valueOf(j)).multiply(Z.valueOf(k).pow(j))).multiply(new Q(Z.valueOf(j)).pow(Z.valueOf(n).add(1).subtract(k).subtract(j).longValueExact())))).toZ());
  }
}
