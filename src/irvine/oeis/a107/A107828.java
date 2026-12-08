package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107828 Indices of primes occurring in A107808.
 * @author Gregory Morse
 */
public class A107828 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107828() {
    super(1, new A107808(), Functions.PRIME_PI::z);
  }
}
