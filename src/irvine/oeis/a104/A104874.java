package irvine.oeis.a104;

import irvine.oeis.prime.PrimeProductSearch;

/**
 * A104874 Semiprimes of the form prime(n)*prime(n+1)*prime(n+2)*prime(n+3) - 1.
 * @author Gregory Morse
 */
public class A104874 extends PrimeProductSearch {

  /** Construct the sequence. */
  public A104874() {
    super(Mode.SEMIPRIME, 4);
  }
}
