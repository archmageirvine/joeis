package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.oeis.a007.A007504;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A378122 a(n) = number of prime divisors of the sum of the first n primes.
 * @author Gregory Morse
 */
public class A378122 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A378122() {
    super(1, (term, n) -> Functions.OMEGA.z(term), new A007504());
  }
}
