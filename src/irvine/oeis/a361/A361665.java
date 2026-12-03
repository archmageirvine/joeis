package irvine.oeis.a361;

import irvine.oeis.DirectSequence;
import irvine.oeis.a074.A074206;
import irvine.oeis.a181.A181821;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A361665 Number of ordered factorizations of p_1^x_1 * ... * p_k^x_k, where (x_1, ..., x_k) is the partition with Heinz number n and p_1, ..., p_k are distinct primes.
 * @author Gregory Morse
 */
public class A361665 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A361665() {
    super(1, DirectSequence.create(new A074206()), new A181821());
  }
}
