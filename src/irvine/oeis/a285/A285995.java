package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.CircleArrangements;
import irvine.oeis.Sequence0;

/**
 * A285995 Number of arrangements of n circles in the affine plane such that at least two of the circles meet.
 * @author Georg Fischer
 */
public class A285995 extends Sequence0 {

  private final CircleArrangements mCounter = new CircleArrangements();
  private int mN = -1;

  @Override
  public Z next() {
    return mCounter.intersecting(++mN);
  }
}
