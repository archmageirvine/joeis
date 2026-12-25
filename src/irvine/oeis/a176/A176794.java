package irvine.oeis.a176;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176794 Triangle read by rows: T(n, k) = 2^n*(q^k - 1)*(q^(n - k) - 1) + 1, where q = 3.
 * @author Gregory Morse
 */
public class A176794 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176794() {
    super(0, 0, 0, (n, k) -> new Q(Z.ONE.shiftLeft(n).multiply(Z.valueOf(3).pow(k).subtract(1))).multiply(new Q(Z.valueOf(3)).pow(Z.valueOf(n).subtract(k).longValueExact()).subtract(1)).add(1).toZ());
  }
}
