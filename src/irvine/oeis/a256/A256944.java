package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.a257.A257282;

/**
 * A256944 Squares which are not the sums of two consecutive nonsquares.
 * @author Gregory Morse
 */
public class A256944 extends A257282 {

  @Override
  public Z next() {
    return super.next().square();
  }
}
