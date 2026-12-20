package irvine.oeis.a197;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A197635 Wieferich-non-Wilson primes: non-Wilson primes that divide their Fermat-Wilson quotient A197633.
 * @author Georg Fischer
 */
public class A197635 extends FilterSequence {

  /** Construct the sequence. */
  public A197635() {
    super(1, new A000040(), p -> {
      // Retain one extra factor of p for the division in the Wilson quotient.
      final Z mod = p.pow(3);
      final long end = p.longValueExact();
      Z f = Z.ONE;
      for (long k = 2; k < end; ++k) {
        f = f.modMultiply(k, mod);
      }
      return f.add(1).divide(p).modPow(p.subtract(1), p.square()).isOne();
    });
  }
}
