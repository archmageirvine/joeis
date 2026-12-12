package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.oeis.a037.A037143;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A368732 Primes whose index is one, another prime number, or a semiprime.
 * @author Gregory Morse
 */
public class A368732 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A368732() {
    super(1, new A037143(), Functions.PRIME::z);
  }
}
