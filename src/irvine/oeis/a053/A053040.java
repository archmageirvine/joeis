package irvine.oeis.a053;

import irvine.math.group.AffineGroupCycleIndex;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A053040 Number of self-complementary types of Boolean functions of n variables under action of affine self-dual group M(n,2).
 * @author Gregory Morse
 */
public class A053040 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    // Complementing the output permits alternating colors on even cycles only.
    return AffineGroupCycleIndex.stabilizer(++mN, true).apply(0, 1).toZ();
  }
}
