package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A091923 Primes whose decimal representations interpreted in base 11 are not prime.
 * @author Gregory Morse
 */
public class A091923 extends FilterSequence {

  /** Construct the sequence. */
  public A091923() {
    super(1, new A000040(), p -> !new Z(p.toString(), 11).isPrime());
  }
}
