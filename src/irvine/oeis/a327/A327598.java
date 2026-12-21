package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A327598 Number of colored integer partitions of n using all colors of a 2-set such that all parts have different color patterns and a pattern for part i has i colors in (weakly) increasing order.
 * @author Gregory Morse
 */
public class A327598 extends Sequence0 {

  private final A327116 mTable = new A327116();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mTable.a(mN, 2);
  }
}
