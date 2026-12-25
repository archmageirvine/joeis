package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A122765 Triangle read by rows: Let p(k, x) = x*p(k-1, x) - p(k-2, x). Then T(k,x) = dp(k,x)/dx.
 * @author Gregory Morse
 */
public class A122765 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A122765() {
    super(1, 1, 1, (n, k) -> Z.NEG_ONE.pow(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).add(1), Z.TWO)).multiply(k).multiply(Functions.BINOMIAL.z(new Q(Z.valueOf(n).add(k), 2).floor(), Z.valueOf(k))));
  }
}
