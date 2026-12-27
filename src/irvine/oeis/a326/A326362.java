package irvine.oeis.a326;

import irvine.math.z.Z;

/**
 * A326362 Number of maximal intersecting antichains of nonempty, non-singleton subsets of {1..n}.
 * @author Gregory Morse
 */
public class A326362 extends A326363 {

  private int mN = -1;

  @Override
  public Z next() {
    final Z all = super.next();
    return ++mN < 2 ? Z.ONE : all.subtract(mN + 1);
  }
}
