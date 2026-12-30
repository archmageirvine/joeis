package irvine.oeis.a001;

import irvine.math.group.AffineGroupCycleIndex;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A001289 Number of equivalence classes of Boolean functions modulo linear functions.
 * @author Gregory Morse
 */
public class A001289 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return AffineGroupCycleIndex.affineFunctionOrbits(++mN);
  }
}
