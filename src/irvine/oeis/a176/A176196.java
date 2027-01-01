package irvine.oeis.a176;

import irvine.oeis.FilterSequence;
import irvine.oeis.a091.A091367;

/**
 * A176196 Primes such that the sum of k-th powers of digits, for each of k = 1, 2, 3, and 4, is also a prime.
 * @author Gregory Morse
 */
public class A176196 extends FilterSequence {

  /** Construct the sequence. */
  public A176196() {
    super(1, new A176179(), p -> A091367.isPrimeSum(p, 4));
  }
}
