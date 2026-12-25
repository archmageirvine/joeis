package irvine.oeis.a107;

import irvine.oeis.prime.PrimeProductSearch;

/**
 * A107058 a(n) = smallest number m&gt;0 such that prime(n)*prime(n+1)-m is a prime.
 * @author Gregory Morse
 */
public class A107058 extends PrimeProductSearch {

  /** Construct the sequence. */
  public A107058() {
    super(Mode.PREVIOUS_PRODUCT);
  }
}
