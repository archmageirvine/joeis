package irvine.oeis.a147;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A147859 Chromatic polynomial pi_n(z) of the helm graph H_n evaluated at z=n.
 * @author Gregory Morse
 */
public class A147859 extends LambdaSequence {
  /** Construct the sequence. */
  public A147859() {
    super(1, n -> {
      final Z q = Z.valueOf(n);
      final Z b = q.subtract(2);
      return q.multiply(q.subtract(1).pow(n)).multiply(b.pow(n).signedAdd((n & 1) == 0, b));
    });
  }
}
