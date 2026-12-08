package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107821 Indices of primes occurring in A107801.
 * @author Gregory Morse
 */
public class A107821 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107821() {
    super(1, new A107801(), Functions.PRIME_PI::z);
  }
}
