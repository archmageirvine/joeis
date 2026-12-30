package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.a323.A323850;

/**
 * A038177 Number of unbranched mono-5-catapolyheptagons.
 * @author Gregory Morse
 */
public class A038177 extends A323850 {

  private int mN = 1;

  @Override
  public Z next() {
    return count(++mN, 1, false);
  }
}
