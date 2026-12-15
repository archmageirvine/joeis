package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.a002.A002976;

/**
 * A006143 Number of certain self-avoiding walks with n steps on square lattice (see reference for precise definition).
 * @author Sean A. Irvine
 */
public class A006143 extends A002976 {

  @Override
  public Z next() {
    return nextCounts()[1];
  }
}
