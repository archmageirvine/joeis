package irvine.oeis.a316;

import irvine.math.z.Z;

/**
 * A316851 Consider integer triangles as listed in rows of table A316841. Sequence gives perimeters of these triangles in the same order.
 * @author Gregory Morse
 */
public class A316851 extends A316841 {

  @Override
  public Z next() {
    advance();
    return Z.valueOf(mI + mJ + mK);
  }
}
