package irvine.oeis.a127;

import irvine.oeis.ConsecutiveFactorProducts;
import irvine.oeis.a000.A000040;

/**
 * A127343 Product of 11 consecutive primes.
 * @author Gregory Morse
 */
public class A127343 extends ConsecutiveFactorProducts {

  /** Construct the sequence. */
  public A127343() {
    super(new A000040(), 11, 11);
  }
}
