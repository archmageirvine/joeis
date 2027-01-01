package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.a107.A107755;

/**
 * A137821 Numbers k such that Sum_{j=1..2k} Catalan(j) == 0 (mod 3).
 * @author Gregory Morse
 */
public class A137821 extends A107755 {

  @Override
  public Z next() {
    Z n;
    do {
      n = super.next();
    } while (n.isOdd());
    return n.divide2();
  }
}
