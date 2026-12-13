package irvine.oeis.a093;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A093013 Numbers n such that 10*n-3 and 10*n+3 are both primes.
 * @author Gregory Morse
 */
public class A093013 extends FilterSequence {

  /** Construct the sequence. */
  public A093013() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k.multiply(10).subtract(3))
      && ExactPrimePredicate.is(k.multiply(10).add(3)));
  }
}
