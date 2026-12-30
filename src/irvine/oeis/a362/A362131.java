package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.a360.A360179;

/**
 * A362131 a(n) = smallest missing number u in A360179(1..n).
 * @author Gregory Morse
 */
public class A362131 extends A360179 {

  private int mLeast = 1;

  @Override
  public Z next() {
    super.next();
    while (seen(mLeast)) {
      ++mLeast;
    }
    return Z.valueOf(mLeast);
  }
}
