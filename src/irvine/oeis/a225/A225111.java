package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.BoxBoundaryPaths;

/**
 * A225111 Number of lattice paths without interior points from {n}^n to {0}^n using steps that decrement one component by 1.
 * @author Gregory Morse
 */
public class A225111 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return BoxBoundaryPaths.count(mN, mN);
  }
}
