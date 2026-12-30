package irvine.oeis.a301;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A301650 Number of longest cycles in the n-Apollonian network.
 * @author Gregory Morse
 */
public class A301650 extends Sequence1 {

  private int mN = 0;
  private Z mD = Z.ONE;

  @Override
  public Z next() {
    // The three Hamiltonian cycles of K4 each lift in four ways at level 2.
    if (++mN <= 2) {
      return mN == 1 ? Z.THREE : Z.valueOf(12);
    }
    // Leading terms in Howroyd's path recurrence: D' = 3D^2, C' = 2D^3.
    // From level 3 onwards only 9C'D'^2 contributes to the longest cycles.
    final Z c = mD.pow(3).multiply2();
    mD = mD.square().multiply(3);
    return c.multiply(mD.square()).multiply(9);
  }
}
