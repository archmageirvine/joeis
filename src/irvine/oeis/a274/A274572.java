package irvine.oeis.a274;

import irvine.math.z.Z;

/**
 * A274572 Column 1 of triangle A274570.
 * @author Gregory Morse
 */
public class A274572 extends A274570 {

  @Override
  public Z next() {
    return nextColumn(1);
  }
}
