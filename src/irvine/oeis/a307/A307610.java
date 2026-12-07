package irvine.oeis.a307;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a054.A054845;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A307610 Number of partitions of prime(n) into consecutive primes.
 * @author Gregory Morse
 */
public class A307610 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A307610() {
    super(1, DirectSequence.create(new A054845()), new A000040());
  }
}
