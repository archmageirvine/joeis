package irvine.oeis.a107;

import irvine.oeis.prime.PrimeProductSearch;

/**
 * A107060 a(n) = smallest number m &gt;=0 such that n*prime(n)-m is a prime.
 * @author Gregory Morse
 */
public class A107060 extends PrimeProductSearch {

  /** Construct the sequence. */
  public A107060() {
    super(Mode.AT_MOST_MULTIPLE);
  }
}
