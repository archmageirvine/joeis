package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.a115.A115627;

/**
 * A353068 Irregular triangle read by rows: T(n,k) = n - multiplicity of prime(k) as a divisor of n!.
 * @author Gregory Morse
 */
public class A353068 extends A115627 {

  private long mN = 1;

  @Override
  protected Z term(final long p, final long exponent) {
    if (p == 2) {
      ++mN;
    }
    return Z.valueOf(mN - exponent);
  }
}
