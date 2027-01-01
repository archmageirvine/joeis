package irvine.oeis.a326;

import irvine.math.z.Z;

/**
 * A326700 Denominator of the average position of a 1 in the reversed binary expansion of n.
 * @author Gregory Morse
 */
public class A326700 extends A326699 {

  @Override
  public Z next() {
    return average().den();
  }
}
