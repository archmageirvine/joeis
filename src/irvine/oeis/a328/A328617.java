package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A328617 Multiplicative function replacing each nonzero remainder of a prime exponent modulo its prime by the corresponding inverse.
 * @author Gregory Morse
 */
public class A328617 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A328617() {
    super(1, (p, e) -> {
      final Z remainder = Z.valueOf(e).mod(p);
      return remainder.isZero() ? p.pow(e) : p.pow(Z.valueOf(e).subtract(remainder).add(remainder.modInverse(p)));
    });
  }
}
