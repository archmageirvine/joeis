package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A366510 Largest prime divisor of n which is &lt; sqrt(n), 1 if n is prime, square of prime or 1.
 * @author Gregory Morse
 */
public class A366510 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A366510() {
    super(1, Z.ONE, Z::max, (n, d) -> d.square().compareTo(n) < 0 && d.isProbablePrime() ? d : Z.ONE);
  }
}
