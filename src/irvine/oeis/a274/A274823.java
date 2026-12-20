package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.CircleArrangements;
import irvine.oeis.Sequence1;

/**
 * A274823 Total number of regions in all arrangements of n circles in the affine plane, excluding the regions that do not belong to the circles.
 * @author Georg Fischer
 */
public class A274823 extends Sequence1 {

  private final CircleArrangements mCounter = new CircleArrangements();
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.regions(++mN, true);
  }
}
