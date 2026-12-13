package irvine.oeis.a091;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A091992 Numbers n such that 5*n-3 and 5*n+3 are both primes.
 * @author Gregory Morse
 */
public class A091992 extends FilterSequence {

  /** Construct the sequence. */
  public A091992() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k.multiply(5).subtract(3))
      && ExactPrimePredicate.is(k.multiply(5).add(3)));
  }
}
