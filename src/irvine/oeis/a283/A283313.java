package irvine.oeis.a283;

import irvine.math.z.Z;

/**
 * A283313 Smallest missing number after A283312(n) has been found.
 * @author Gregory Morse
 */
public class A283313 extends A283312 {

  @Override
  public Z next() {
    super.next();
    return Z.valueOf(leastUnused());
  }
}
