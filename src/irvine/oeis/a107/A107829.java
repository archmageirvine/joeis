package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107829 Indices of primes occurring in A107809.
 * @author Gregory Morse
 */
public class A107829 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107829() {
    super(1, new A107809(), Functions.PRIME_PI::z);
  }
}
