package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A373243 a(n) = sum for all integer partitions of n of the difference between number of different parts and number of different multiplicities.
 * @author Gregory Morse
 */
public class A373243 extends A373271 {

  private Z mTotal = Z.ZERO;
  private int mN;

  @Override
  public Z next() {
    // Deleting one marked distinct part of size k leaves a partition of n - k.
    mTotal = mTotal.add(Functions.PARTITIONS.z(mN++));
    return mTotal.subtract(super.next());
  }
}
