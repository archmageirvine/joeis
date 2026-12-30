package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A258409 Greatest common divisor of all (d-1)'s, where the d's are the positive divisors of n.
 * @author Gregory Morse
 */
public class A258409 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A258409() {
    super(2, Z.ZERO, Z::gcd, (n, d) -> d.subtract(1));
  }
}
