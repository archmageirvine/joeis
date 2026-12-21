package irvine.oeis.a316;

import irvine.math.z.Z;

/**
 * A316852 Consider primitive integer triangles as listed in rows of table A316842. Sequence gives perimeters of these triangles in the same order.
 * @author Gregory Morse
 */
public class A316852 extends A316842 {

  @Override
  public Z next() {
    advance();
    return Z.valueOf(mI + mJ + mK);
  }
}
