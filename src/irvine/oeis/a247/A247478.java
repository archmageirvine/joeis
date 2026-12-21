package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A247478 Primes p such that (p^4 + 5)/6 is prime.
 * @author Gregory Morse
 */
public class A247478 extends FilterSequence {

  /** Construct the sequence. */
  public A247478() {
    super(1, new A000040(), p -> p.compareTo(Z.THREE) > 0 && p.pow(4).add(5).divide(6).isProbablePrime());
  }
}
