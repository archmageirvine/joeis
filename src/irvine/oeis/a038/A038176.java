package irvine.oeis.a038;

import irvine.math.z.Z;

/**
 * A038176 A038175/2.
 * @author Gregory Morse
 */
public class A038176 extends A038175 {

  @Override
  public Z next() {
    return super.next().divide2();
  }
}
