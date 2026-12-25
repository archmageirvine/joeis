package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156864 Triangle read by rows: T(n, k) = 2^k - binomial(n+1, k+1) - ((2*k-n)/(k+1)) * binomial(n+1, k).
 * @author Gregory Morse
 */
public class A156864 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156864() {
    super(1, 1, 1, (n, k) -> new Q(Z.ONE.shiftLeft(k).subtract(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k).add(1)))).subtract(new Q(Z.TWO.multiply(k).subtract(n), Z.valueOf(k).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k)))).toZ());
  }
}
