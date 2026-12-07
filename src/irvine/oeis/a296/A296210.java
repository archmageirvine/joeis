package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A296210 Characteristic function for A104210: a(n) = 1 if n is divisible by at least 2 consecutive primes, 0 otherwise.
 * otherwise.
 * @author Gregory Morse
 */
public class A296210 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A296210() {
    super(1, new A003961(), (n, v) -> Z.ONE.equals(v.gcd(n)) ? Z.ZERO : Z.ONE);
  }
}
