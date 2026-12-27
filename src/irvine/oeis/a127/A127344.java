package irvine.oeis.a127;

import irvine.oeis.ConsecutiveFactorProducts;
import irvine.oeis.a000.A000040;

/**
 * A127344 Product of 12 consecutive primes.
 * @author Gregory Morse
 */
public class A127344 extends ConsecutiveFactorProducts {

  /** Construct the sequence. */
  public A127344() {
    super(new A000040(), 12, 12);
  }
}
