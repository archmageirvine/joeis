package irvine.oeis.a171;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A171712 Triangle T(n,k) read by rows. Coloring of sectors in a circle.
 * @author Gregory Morse
 */
public class A171712 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A171712() {
    super(1, 1, 1, (n, k) -> (Z.valueOf(k).isOne() ? new Q(Z.ONE) : (Z.valueOf(k).equals(Z.valueOf(n)) ? new Q(Z.FIVE.subtract(Z.NEG_ONE.pow(n)), 2) : new Q(Z.NEG_ONE.pow(k).add(3), 2))).toZ());
  }
}
