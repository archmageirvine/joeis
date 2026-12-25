package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A131239 Triangle, T(n,k) = 3*A007318(n,k) - 2*A046854(n,k), read by rows.
 * @author Gregory Morse
 */
public class A131239 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A131239() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(3).subtract(Functions.BINOMIAL.z(new Q(Z.valueOf(n).add(k), 2).floor(), Z.valueOf(k)).multiply(2)));
  }
}
