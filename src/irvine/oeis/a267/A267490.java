package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A267490 Primes whose base-8 representation is a perfect square in base 10.
 * @author Gregory Morse
 */
public class A267490 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      final String s = mN.square().toString();
      if (s.indexOf('8') < 0 && s.indexOf('9') < 0) {
        final Z p = new Z(s, 8);
        if (p.isProbablePrime()) {
          return p;
        }
      }
    }
  }
}
