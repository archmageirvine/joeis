package irvine.oeis.a261;

import irvine.math.z.QuadraticFibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A261580 Primes p such that A214028(p) is odd.
 * @author Gregory Morse
 */
public class A261580 extends FilterSequence {

  /** Construct the sequence. */
  public A261580() {
    super(1, new A000040(), p -> QuadraticFibonacci.primeRank(2, p).isOdd());
  }
}
