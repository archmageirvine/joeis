package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.a005.A005231;

/**
 * A266874 Excess of the odd abundant numbers that are congruent to 1 mod 4 over those that are congruent to 3 mod 4.
 * @author Gregory Morse
 */
public class A266874 extends A005231 {

  private long mExcess = 0;

  @Override
  public Z next() {
    mExcess += super.next().mod(4) == 1 ? 1 : -1;
    return Z.valueOf(mExcess);
  }
}
