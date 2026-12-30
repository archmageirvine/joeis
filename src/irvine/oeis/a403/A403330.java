package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.a098.A098504;

/**
 * A403330 Number of compositions of 2n into parts with multiplicity 2.
 * @author Gregory Morse
 */
public class A403330 extends A098504 {

  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ONE : count(mN, 2);
  }
}
