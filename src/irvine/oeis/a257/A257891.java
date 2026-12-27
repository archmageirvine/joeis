package irvine.oeis.a257;

import irvine.oeis.ConsecutiveFactorProducts;
import irvine.oeis.a000.A000040;

/**
 * A257891 Numbers that are products of at least three consecutive primes.
 * @author Gregory Morse
 */
public class A257891 extends ConsecutiveFactorProducts {

  /** Construct the sequence. */
  public A257891() {
    super(new A000040(), 3);
  }
}
