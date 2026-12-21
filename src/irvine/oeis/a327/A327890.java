package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a309.A309973;

/**
 * A327890 Number of colored integer partitions of n using all colors of a 2-set such that parts i have distinct color patterns in arbitrary order and each pattern for a part i has i colors in (weakly) increasing order.
 * @author Gregory Morse
 */
public class A327890 extends Sequence0 {

  private final A309973 mTable = new A309973();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mTable.a(mN, 2);
  }
}
