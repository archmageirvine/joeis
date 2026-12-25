package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.LeafColoringOrbits;
import irvine.oeis.tree.LeafColoringOrbits.Mode;

/**
 * A318226 Number of inequivalent leaf-colorings of rooted trees with n nodes.
 * @author Gregory Morse
 */
public class A318226 extends Sequence1 {
  private final LeafColoringOrbits mCounter = new LeafColoringOrbits(Mode.VERTICES);
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return mCounter.atMost(mN, Math.max(1, mN - 1));
  }
}
