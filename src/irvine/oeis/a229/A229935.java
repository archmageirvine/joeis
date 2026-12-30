package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.a006.A006128;

/**
 * A229935 Total number of parts in all compositions of n with at least two parts in increasing order.
 * @author Gregory Morse
 */
public class A229935 extends A006128 {

  private int mN = -1;

  @Override
  public Z next() {
    // The compositions without an ascent are the partitions.
    final Z parts = super.next();
    return ++mN == 0 ? Z.ZERO : Z.valueOf(mN + 1).shiftLeft(mN - 1).divide2().subtract(parts);
  }
}
