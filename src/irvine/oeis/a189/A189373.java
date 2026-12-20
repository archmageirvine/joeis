package irvine.oeis.a189;

import irvine.math.z.Z;
import irvine.oeis.a061.A061644;

/**
 * A189373 Perfect numbers k such that k+1 is prime.
 * @author Georg Fischer
 */
public class A189373 extends A061644 {

  @Override
  public Z next() {
    return super.next().subtract(1);
  }
}
