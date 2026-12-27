package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A401725 Numbers k such that A276085(k) is a multiple of A342001(k), where A342001(k) = A003415(k)/A003557(k), and A276085 is fully additive with a(p) = p#/p.
 * @author Gregory Morse
 */
public class A401725 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A401725() {
    super(1, 1, n -> {
      if (n == 1) {
        return true;
      }
      final Z d = Functions.ARD.z(n).divide(Z.valueOf(n).divide(Functions.RAD.z(n)));
      return d.isOne() || Functions.PRIMORIAL_BASE_LOG.z(n).mod(d).isZero();
    });
  }
}
