package irvine.oeis.a128;

import irvine.math.z.Z;

/**
 * A128601 a(n) = the denominator of the continued fraction [1;floor(n/(n-1)),floor(n/(n-2)),...,floor(n/1)].
 * @author Gregory Morse
 */
public class A128601 extends A128599 {

  @Override
  public Z next() {
    return value(++mN, true).den();
  }
}
