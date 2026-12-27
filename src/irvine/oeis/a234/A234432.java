package irvine.oeis.a234;

import irvine.oeis.a000.A000040;
import irvine.oeis.a123.A123096;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234432 Primes which are the arithmetic mean of the squares of six consecutive primes.
 * @author Gregory Morse
 */
public class A234432 extends A123096 {

  /** Construct the sequence. */
  public A234432() {
    super(new SimpleTransformSequence(new A000040(), t -> t.pow(2)), 6, PRIME);
  }
}
