package irvine.oeis.a103;

import irvine.oeis.prime.PrimeProductSearch;

/**
 * A103614 Semiprimes of the form prime(n)*prime(n+1)*prime(n+2) - 1.
 * @author Gregory Morse
 */
public class A103614 extends PrimeProductSearch {

  /** Construct the sequence. */
  public A103614() {
    super(Mode.SEMIPRIME, 3);
  }
}
