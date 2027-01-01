package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A401934 a(n) = A276085(n) mod A083345(n), where A083345 is the numerator of the fully additive function with a(p) = 1/p, and A276085 is fully additive with a(p) = p#/p.
 * @author Gregory Morse
 */
public class A401934 extends LambdaSequence {

  /** Construct the sequence. */
  public A401934() {
    super(2, n -> {
      final Z d = Functions.ARD.z(n);
      return Functions.PRIMORIAL_BASE_LOG.z(n).mod(d.divide(d.gcd(Z.valueOf(n))));
    });
  }
}
