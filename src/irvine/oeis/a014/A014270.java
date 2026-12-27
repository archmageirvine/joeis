package irvine.oeis.a014;

import irvine.math.z.Z;

/**
 * A014270 Number of trees on n nodes with forbidden limbs.
 * @author Sean A. Irvine
 */
public class A014270 extends A014267 {

  @Override
  public Z next() {
    super.next();
    return unrooted().add(mN == 9 || mN == 11 ? 1 : 0);
  }
}
