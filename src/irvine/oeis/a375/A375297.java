package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.VincularCompositionCounts;
import irvine.oeis.a189.A189076;

/**
 * A375297 Number of integer compositions of n matching both of the dashed patterns 23-1 and 1-32.
 * @author Gregory Morse
 */
public class A375297 extends A189076 {

  private int mN = -1;

  @Override
  public Z next() {
    final Z all = ++mN == 0 ? Z.ONE : Z.ONE.shiftLeft(mN - 1);
    return all.subtract(super.next().multiply2()).add(VincularCompositionCounts.joint(mN));
  }
}
