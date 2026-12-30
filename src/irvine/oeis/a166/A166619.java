package irvine.oeis.a166;

import irvine.oeis.a105.A105720;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A166619 Primes in A105720.
 * @author Gregory Morse
 */
public class A166619 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A166619() {
    super(new A105720());
  }
}
