package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.a274.A274923;

/**
 * A268038 List of y-coordinates of point moving in clockwise square spiral.
 * @author Gregory Morse
 */
public class A268038 extends A274923 {

  @Override
  public Z next() {
    return super.next().negate();
  }
}
