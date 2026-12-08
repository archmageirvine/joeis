package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107822 Indices of primes occurring in A107802.
 * @author Gregory Morse
 */
public class A107822 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107822() {
    super(1, new A107802(), Functions.PRIME_PI::z);
  }
}
