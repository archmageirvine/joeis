package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.LeafColoringOrbits;
import irvine.oeis.tree.LeafColoringOrbits.Mode;

/**
 * A318231 Number of inequivalent leaf-colorings of series-reduced rooted trees with n nodes.
 * @author Gregory Morse
 */
public class A318231 extends Sequence1 {
  private final LeafColoringOrbits mCounter = new LeafColoringOrbits(Mode.REDUCED_VERTICES);
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return mCounter.atMost(mN, Math.max(1, mN - 1));
  }
}
