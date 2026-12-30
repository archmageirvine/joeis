package irvine.oeis.a191;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a022.A022446;

/**
 * A191770 Lim f(f(...f(n)...)) where f(n) is the fractal sequence A022446.
 * @author Gregory Morse
 */
public class A191770 extends Sequence1 {

  private final A022446 mF = new A022446();
  private long mN = 0;

  @Override
  public Z next() {
    long n = ++mN;
    while (true) {
      final long t = mF.a(n - 1).longValueExact();
      if (t == n) {
        return Z.valueOf(n);
      }
      n = t;
    }
  }
}
