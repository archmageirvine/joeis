package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400078 a(n) = b(n,n) where b(n,1) = 1 and b(n,k+1) = b(n,k) + (b(n,k) mod n).
 * @author Sean A. Irvine
 */
public class A400078 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z b = Z.ONE;
    for (long k = 2; k <= mN; ++k) {
      b = b.add(b.mod(mN));
    }
    return b;
  }
}
