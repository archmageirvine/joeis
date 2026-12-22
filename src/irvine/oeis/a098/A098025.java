package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A098025 p and 2p-1 are both Pythagorean primes, i.e., congruent to 1 (mod 4).
 * @author Gregory Morse
 */
public class A098025 extends FilterSequence {

  /** Construct the sequence. */
  public A098025() {
    super(1, new A000040(), n ->
      n.mod(Z.valueOf(4)).equals(Z.valueOf(1)) && n.multiply(2).subtract(1).isProbablePrime() && n
        .multiply(2).subtract(1).mod(Z.valueOf(4)).equals(Z.valueOf(1)));
  }
}
