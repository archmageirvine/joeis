package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107823 Indices of primes occurring in A107803.
 * @author Gregory Morse
 */
public class A107823 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107823() {
    super(1, new A107803(), Functions.PRIME_PI::z);
  }
}
