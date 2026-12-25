package irvine.oeis.a104;

import irvine.oeis.prime.PrimeProductSearch;

/**
 * A104875 Semiprimes of the form prime(n)*prime(n+1)*prime(n+2)*prime(n+3)*prime(n+4) - 1.
 * @author Gregory Morse
 */
public class A104875 extends PrimeProductSearch {

  /** Construct the sequence. */
  public A104875() {
    super(Mode.SEMIPRIME, 5);
  }
}
