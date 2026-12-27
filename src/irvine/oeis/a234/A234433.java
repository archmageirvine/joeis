package irvine.oeis.a234;

import irvine.oeis.a000.A000040;
import irvine.oeis.a123.A123096;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234433 Primes which are the arithmetic mean of the cubes of three consecutive primes.
 * @author Gregory Morse
 */
public class A234433 extends A123096 {

  /** Construct the sequence. */
  public A234433() {
    super(new SimpleTransformSequence(new A000040(), t -> t.pow(3)), 3, PRIME);
  }
}
