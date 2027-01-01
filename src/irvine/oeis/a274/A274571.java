package irvine.oeis.a274;

import irvine.math.z.Z;

/**
 * A274571 Column 0 of triangle A274570.
 * @author Gregory Morse
 */
public class A274571 extends A274570 {

  @Override
  public Z next() {
    return nextColumn(0);
  }
}
