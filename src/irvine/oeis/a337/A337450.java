package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000740;

/**
 * A337450 Number of relatively prime compositions of n with no 1's.
 * @author Gregory Morse
 */
public class A337450 extends Sequence0 {

  private final A000740 mCoprime = new A000740();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    // Any composition containing a 1 is already relatively prime.
    return mCoprime.next().subtract(Z.ONE.shiftLeft(mN - 1)).add(Functions.FIBONACCI.z(mN - 1));
  }
}
