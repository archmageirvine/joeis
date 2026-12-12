package irvine.oeis.a179;

import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000688;

/**
 * A179229 a(n) = number of Abelian groups of order 2*n which are not isomorphic to the group of units of the ring Z/kZ for any k.
 * @author Gregory Morse
 */
public class A179229 extends Sequence1 {

  private final A000688 mGroups = new A000688();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(2);
    mGroups.next();
    return mGroups.next().subtract(UnitGroup.numberOfTypes(mN));
  }
}
