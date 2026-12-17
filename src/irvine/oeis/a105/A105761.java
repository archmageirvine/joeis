package irvine.oeis.a105;

import irvine.oeis.a066.A066178;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A105761 Prime Fibonacci 7-step numbers, A066178.
 * @author Georg Fischer
 */
public class A105761 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A105761() {
    super(new A066178());
  }
}
