package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107825 Indices of primes occurring in A107805.
 * @author Gregory Morse
 */
public class A107825 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107825() {
    super(1, new A107805(), Functions.PRIME_PI::z);
  }
}
