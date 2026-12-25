package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.BoxBoundaryPaths;

/**
 * A225221 Number of lattice paths without interior points from {4}^n to {0}^n using steps that decrement one component by 1.
 * @author Gregory Morse
 */
public class A225221 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return BoxBoundaryPaths.count(4, mN);
  }
}
