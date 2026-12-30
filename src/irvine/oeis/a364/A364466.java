package irvine.oeis.a364;

import irvine.math.z.Z;

/**
 * A364466 Number of subsets of {1..n} where some element is a difference of two consecutive elements.
 * @author Gregory Morse
 */
public class A364466 extends A364463 {

  private int mN = -1;

  @Override
  public Z next() {
    return Z.ONE.shiftLeft(++mN).subtract(super.next());
  }
}
