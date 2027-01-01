package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A284263 a(n) = A252459(2*A000040(n)), a(0) = 0 by convention.
 * @author Gregory Morse
 */
public class A284263 extends Sequence0 {

  private long mN = -1;
  private long mShift = 0;

  @Override
  public Z next() {
    // Find the first block of n successive primes with last prime below the square of the first.
    if (++mN > 0) {
      while (Functions.PRIME.z(mShift + mN).compareTo(Functions.PRIME.z(mShift + 1).square()) >= 0) {
        ++mShift;
      }
    }
    return Z.valueOf(mShift);
  }
}
