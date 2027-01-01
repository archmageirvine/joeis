package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A401935 Numbers k such that A276085(k) is a multiple of A083345(k), where A083345 is the numerator of the fully additive function with a(p) = 1/p, and A276085 is fully additive with a(p) = p#/p.
 * @author Gregory Morse
 */
public class A401935 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A401935() {
    super(1, 1, n -> {
      if (n == 1) {
        return true;
      }
      final Z d = Functions.ARD.z(n);
      return Functions.PRIMORIAL_BASE_LOG.z(n).mod(d.divide(d.gcd(Z.valueOf(n)))).isZero();
    });
  }
}
