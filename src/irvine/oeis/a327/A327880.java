package irvine.oeis.a327;

import irvine.oeis.a328.A328056;

/**
 * A327880 Numbers k such that phi(k) &lt; phi(k+1) &lt; phi(k+2) &lt; phi(k+3) where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A327880 extends A328056 {

  /** Construct the sequence. */
  public A327880() {
    super(4, true);
  }
}
