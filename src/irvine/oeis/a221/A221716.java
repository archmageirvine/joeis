package irvine.oeis.a221;

import irvine.math.z.Z;

/**
 * A221716
 * @author Gregory Morse
 */
public class A221716 extends A221715 {

  @Override
  public Z next() {
    super.next();
    return Z.valueOf(mLength);
  }
}
