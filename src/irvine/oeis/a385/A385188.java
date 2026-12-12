package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.math.zi.GaussianUnits;
import irvine.math.zi.Zi;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002145;

/**
 * A385188 Primes p == 3 (mod 4) such that the multiplicative order of 2+-i modulo p in Gaussian integers (A385165) is not divisible by 2 or 3.
 * @author Gregory Morse
 */
public class A385188 extends FilterSequence {

  /** Construct the sequence. */
  public A385188() {
    super(1, new A002145(), p -> {
      Z odd = p.square().subtract(1).makeOdd();
      while (odd.mod(3) == 0) {
        odd = odd.divide(3);
      }
      final Zi g = new Zi(2, 1);
      final boolean one = GaussianUnits.powMod(g, odd, p).equals(Zi.ONE);
      return one;
    });
  }
}
