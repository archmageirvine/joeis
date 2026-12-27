package irvine.oeis.a014;

import irvine.math.z.Z;

/**
 * A014281 Number of trees on n nodes with forbidden limbs.
 * @author Sean A. Irvine
 */
public class A014281 extends A014280 {

  @Override
  public Z next() {
    super.next();
    return unrooted().add(mN == 5 || mN == 6 ? 1 : 0);
  }
}
