package irvine.oeis.a282;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A282324 Greater of twin primes congruent to 19 (mod 30).
 * @author Gregory Morse
 */
public class A282324 extends FilterSequence {

  /** Construct the sequence. */
  public A282324() {
    super(1, new A000040(), n -> n.subtract(2).isProbablePrime() && n.mod(Z.valueOf(30)).equals(Z.valueOf(19)));
  }
}
