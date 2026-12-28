package irvine.oeis.a055;

import irvine.math.z.Z;

/**
 * A055878 Least positive sequence with Hankel transform {1,1,1,1,1,...}.
 * @author Gregory Morse
 */
public class A055878 extends A055877 {

  @Override
  protected Z even(final Z prev) {
    return Z.ONE;
  }
}
