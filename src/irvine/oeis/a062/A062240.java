package irvine.oeis.a062;

import irvine.math.group.BinarySubgroupCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A062240 Number of subgroups of Chevalley group A_n(2) (the group of nonsingular n X n matrices over GF(2) ).
 * @author Gregory Morse
 */
public class A062240 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return Z.valueOf(BinarySubgroupCounts.count(++mN, false));
  }
}
