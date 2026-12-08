package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107832 Indices of primes occurring in A107812.
 * @author Gregory Morse
 */
public class A107832 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107832() {
    super(1, new A107812(), Functions.PRIME_PI::z);
  }
}
