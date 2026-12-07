package irvine.oeis.a354;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000203;
import irvine.oeis.a267.A267099;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A354103 a(n) = sigma(A267099(n)), where A267099 is fully multiplicative involution swapping the positions of 4k+1 and 4k+3 primes, and sigma is the sum of divisors function.
 * and 4k+3 primes, and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A354103 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A354103() {
    super(1, DirectSequence.create(new A000203()), new A267099());
  }
}
