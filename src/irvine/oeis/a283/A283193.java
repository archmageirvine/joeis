package irvine.oeis.a283;

import irvine.math.z.Z;

/**
 * A283193
 * @author Gregory Morse
 */
public class A283193 extends A283192 {

  @Override
  public Z next() {
    super.next();
    return partialSum();
  }
}
