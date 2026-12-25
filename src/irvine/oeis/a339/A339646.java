package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.LeafColoringOrbits;
import irvine.oeis.tree.LeafColoringOrbits.Mode;

/**
 * A339646 Number of inequivalent leaf colorings of series-reduced planted trees with n leaves using at most 2 colors.
 * @author Gregory Morse
 */
public class A339646 extends Sequence1 {
  private final LeafColoringOrbits mCounter = new LeafColoringOrbits(Mode.LEAVES);
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return mCounter.atMost(mN, 2);
  }
}
