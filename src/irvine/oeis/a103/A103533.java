package irvine.oeis.a103;

import irvine.oeis.prime.PrimeProductSearch;

/**
 * A103533 Even semiprimes of the form prime(n)*prime(n+1) - 1.
 * @author Gregory Morse
 */
public class A103533 extends PrimeProductSearch {

  /** Construct the sequence. */
  public A103533() {
    super(Mode.EVEN_SEMIPRIME, 2);
  }
}
