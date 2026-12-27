package irvine.oeis.a234;

import irvine.oeis.a000.A000040;
import irvine.oeis.a123.A123096;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234364 Primes which are the arithmetic mean of the squares of four consecutive primes.
 * @author Gregory Morse
 */
public class A234364 extends A123096 {

  /** Construct the sequence. */
  public A234364() {
    super(new SimpleTransformSequence(new A000040(), t -> t.pow(2)), 4, PRIME);
  }
}
