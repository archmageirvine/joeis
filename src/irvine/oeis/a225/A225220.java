package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.BoxBoundaryPaths;

/**
 * A225220 Number of lattice paths without interior points from {n}^4 to {0}^4 using steps that decrement one component by 1.
 * @author Gregory Morse
 */
public class A225220 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return BoxBoundaryPaths.count(mN, 4);
  }
}
