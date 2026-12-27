package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.a188.A188900;

/**
 * A375406 Number of integer compositions of n that match the dashed pattern 3-12.
 * @author Gregory Morse
 */
public class A375406 extends A188900 {

  private int mN = -1;

  @Override
  public Z next() {
    final Z all = ++mN == 0 ? Z.ONE : Z.ONE.shiftLeft(mN - 1);
    return all.subtract(super.next());
  }
}
