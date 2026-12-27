package irvine.oeis.a354;

import irvine.oeis.a348.A348746;

/**
 * A354091 Fully multiplicative prime shift where the primes of the form 3k+2 are replaced by the next larger such prime, and primes of the form 3k and 3k+1 stay as they are.
 * @author Gregory Morse
 */
public class A354091 extends A348746 {

  /** Construct the sequence. */
  public A354091() {
    super(3, 2, false);
  }
}
