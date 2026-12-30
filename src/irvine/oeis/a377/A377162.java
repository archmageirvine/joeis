package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.a077.A077818;

/**
 * A377162 a(n) is the denominator corresponding to A377161(n).
 * @author Gregory Morse
 */
public class A377162 extends A077818 {

  @Override
  public Z next() {
    return probability().den();
  }
}
