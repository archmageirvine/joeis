package irvine.oeis.a234;

import irvine.oeis.FilterSequence;
import irvine.oeis.a034.A034961;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234973 Primes that are 6 plus the sum of three consecutive primes.
 * @author Gregory Morse
 */
public class A234973 extends FilterSequence {

  /** Construct the sequence. */
  public A234973() {
    super(1, new SimpleTransformSequence(new A034961(), t -> t.add(6)), PRIME);
  }
}
