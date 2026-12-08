package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107827 Indices of primes occurring in A107807.
 * @author Gregory Morse
 */
public class A107827 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107827() {
    super(1, new A107807(), Functions.PRIME_PI::z);
  }
}
