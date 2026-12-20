package irvine.oeis.a152;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A152413 Generalized Wilson primes of order 17; or primes p such that p^2 divides 16!(p-17)! + 1.
 * @author Georg Fischer
 */
public class A152413 extends FilterSequence {

  /** Construct the sequence. */
  public A152413() {
    super(1, new A000040(), p -> {
      if (p.compareTo(17) < 0) {
        return false;
      }
      final Z mod = p.square();
      Z f = Functions.FACTORIAL.z(16);
      final long end = p.longValueExact() - 17;
      for (long k = 2; k <= end; ++k) {
        f = f.modMultiply(k, mod);
      }
      return f.add(1).mod(mod).isZero();
    });
  }
}
