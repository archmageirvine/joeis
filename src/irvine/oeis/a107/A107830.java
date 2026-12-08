package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107830 Indices of primes occurring in A107810.
 * @author Gregory Morse
 */
public class A107830 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107830() {
    super(1, new A107810(), Functions.PRIME_PI::z);
  }
}
