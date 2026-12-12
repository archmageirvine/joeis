package irvine.oeis.a276;

import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001248;
import irvine.oeis.a090.A090677;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A276557 Number of partitions of prime(n)^2 into squares of primes.
 * @author Gregory Morse
 */
public class A276557 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A276557() {
    super(1, DirectSequence.create(new A090677()), new A001248());
  }
}
