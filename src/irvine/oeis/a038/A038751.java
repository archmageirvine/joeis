package irvine.oeis.a038;

import irvine.math.z.Z;

/**
 * A038751 A variant of the recurrence for A001190.
 * @author Sean A. Irvine
 */
public class A038751 extends A038750 {

  @Override
  protected Z compute(final Z index) {
    return Z.THREE.equals(index) ? Z.ZERO : super.compute(index);
  }
}
