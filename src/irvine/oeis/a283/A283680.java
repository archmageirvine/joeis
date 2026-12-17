package irvine.oeis.a283;

import irvine.math.z.Z;
import irvine.oeis.a124.A124865;

/**
 * A283680 Odd numbers of the form (p^2 - q^2) / 24 with primes p &gt; q &gt; 3.
 * @author Gregory Morse
 */
public class A283680 extends A124865 {

  @Override
  public Z next() {
    while (true) {
      final Z d = super.next();
      // Divisibility by 24 excludes pairs involving 2 or 3.
      if (d.mod(24) == 0) {
        final Z v = d.divide(24);
        if (v.isOdd()) {
          return v;
        }
      }
    }
  }
}
