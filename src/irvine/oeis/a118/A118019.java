package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.a000.A000587;

/**
 * A118019 Prime complementary Bell numbers (in absolute value).
 * @author Georg Fischer
 */
public class A118019 extends A118018 {

  private final A000587 mBell = new A000587();

  @Override
  public Z next() {
    return mBell.a(super.next()).abs();
  }
}
