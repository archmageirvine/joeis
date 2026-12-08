package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107826 Indices of primes occurring in A107806.
 * @author Gregory Morse
 */
public class A107826 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107826() {
    super(1, new A107806(), Functions.PRIME_PI::z);
  }
}
