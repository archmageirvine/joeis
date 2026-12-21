package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.a320.A320169;

/**
 * A316624 Number of balanced p-trees with n leaves.
 * @author Gregory Morse
 */
public class A316624 extends A320169 {

  @Override
  protected Z leaf(final int n) {
    return n == 1 ? Z.ONE : Z.ZERO;
  }
}
