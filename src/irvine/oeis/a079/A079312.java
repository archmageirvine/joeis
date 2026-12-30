package irvine.oeis.a079;

import irvine.math.z.Z;

/**
 * A079312 a(n) = 4 * A079137(n).
 * @author Gregory Morse
 */
public class A079312 extends A079137 {

  @Override
  public Z next() {
    return super.next().multiply(4);
  }
}
