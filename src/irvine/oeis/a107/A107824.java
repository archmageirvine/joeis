package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107824 Indices of primes occurring in A107804.
 * @author Gregory Morse
 */
public class A107824 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107824() {
    super(1, new A107804(), Functions.PRIME_PI::z);
  }
}
