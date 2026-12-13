package irvine.oeis.a168;

import irvine.math.z.Z;
import irvine.oeis.a059.A059692;

/**
 * A168294 Carryless product n times n+1.
 * @author Gregory Morse
 */
public class A168294 extends A059692 {

  private long mK = -1;

  @Override
  public Z next() {
    return nimProduct(10, ++mK, mK + 1);
  }
}
