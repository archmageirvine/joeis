package irvine.oeis.a376;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A376468 Triangle T read by rows: T(n, k) = (n^2 - 2*n + 3 - (-1)^n + n^2 mod 8) / 2 + 4*k.
 * @author Gregory Morse
 */
public class A376468 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A376468() {
    super(0, 0, 0, (n, k) -> new Q(Z.valueOf(n).pow(2).subtract(Z.valueOf(2).multiply(n)).add(3).subtract(Z.NEG_ONE.pow(n)).add(Z.valueOf(n).pow(2).mod(Z.valueOf(8))), 2).add(Z.valueOf(4).multiply(k)).toZ());
  }
}
