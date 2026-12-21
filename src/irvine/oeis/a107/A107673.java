package irvine.oeis.a107;

import irvine.math.z.Z;

/**
 * A107673 a(n) = A107672(n)/(n+1)^3.
 * @author Gregory Morse
 */
public class A107673 extends A107672 {

  private long mN = 0;

  @Override
  public Z next() {
    return super.next().divide(Z.valueOf(++mN).pow(3));
  }
}
