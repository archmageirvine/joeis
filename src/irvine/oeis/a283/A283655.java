package irvine.oeis.a283;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a004.A004001;

/**
 * A283655 a(n) = b(b(n+1)) - b(n-b(n)+1) where b(n) = A004001(n).
 * @author Gregory Morse
 */
public class A283655 extends Sequence1 {

  private final A004001 mH = new A004001();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return Z.valueOf(mH.a(mH.a(mN + 1)) - mH.a(mN - mH.a(mN) + 1));
  }
}
