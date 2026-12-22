package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A126143 Primes whose sum of the decimal digits of their cubes is also a prime.
 * @author Gregory Morse
 */
public class A126143 extends FilterSequence {

  /** Construct the sequence. */
  public A126143() {
    super(1, new A000040(), n -> Functions.DIGIT_SUM.z(10, n.pow(3)).isProbablePrime());
  }
}
