package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107831 Indices of primes occurring in A107811.
 * @author Gregory Morse
 */
public class A107831 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107831() {
    super(1, new A107811(), Functions.PRIME_PI::z);
  }
}
