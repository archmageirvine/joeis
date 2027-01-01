package irvine.oeis.a274;

import irvine.math.z.Z;

/**
 * A274573 Column 2 of triangle A274570.
 * @author Gregory Morse
 */
public class A274573 extends A274570 {

  @Override
  public Z next() {
    return nextColumn(2);
  }
}
