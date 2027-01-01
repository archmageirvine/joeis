package irvine.oeis.a179;

import irvine.math.z.Z;

/**
 * A179433 Column 1 of triangle A179430.
 * @author Gregory Morse
 */
public class A179433 extends A179430 {

  @Override
  public Z next() {
    return nextColumn(1);
  }
}
