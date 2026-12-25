package irvine.oeis.a128;

import irvine.math.z.Z;

/**
 * A128600 a(n) = the denominator of the continued fraction [[n/1];[n/2],[n/3],..,[n/n]], where [x] is floor(x).
 * @author Gregory Morse
 */
public class A128600 extends A128599 {

  @Override
  public Z next() {
    return value(++mN, false).den();
  }
}
