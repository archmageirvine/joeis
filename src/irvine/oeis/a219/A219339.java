package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A219339 Number of standard Young tableaux for partitions of n into distinct parts with largest part floor(sqrt(2*n)+1/2).
 * @author Gregory Morse
 */
public class A219339 extends Sequence0 {

  private int mN = -1;
  private int mMax = 0;

  @Override
  public Z next() {
    if (++mN > (long) mMax * (mMax + 1) / 2) {
      ++mMax;
    }
    // A partition into distinct parts of size at most mMax must use mMax.
    return A219272.count(mN, mMax);
  }
}
