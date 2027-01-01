package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A117478 Indices of associated primes in A117477.
 * @author Gregory Morse
 */
public class A117478 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A117478() {
    super(0, new A117477(), Functions.PRIME_PI::z);
  }
}
