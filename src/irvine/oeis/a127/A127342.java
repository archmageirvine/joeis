package irvine.oeis.a127;

import irvine.oeis.ConsecutiveFactorProducts;
import irvine.oeis.a000.A000040;

/**
 * A127342 Product of 10 consecutive primes.
 * @author Gregory Morse
 */
public class A127342 extends ConsecutiveFactorProducts {

  /** Construct the sequence. */
  public A127342() {
    super(new A000040(), 10, 10);
  }
}
