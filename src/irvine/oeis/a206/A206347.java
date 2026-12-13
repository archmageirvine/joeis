package irvine.oeis.a206;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A206347 Numbers n such that 10*n+1, 20*n+1, and 30*n+1 are all primes.
 * @author Gregory Morse
 */
public class A206347 extends FilterSequence {

  /** Construct the sequence. */
  public A206347() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k.multiply(10).add(1))
      && ExactPrimePredicate.is(k.multiply(20).add(1))
      && ExactPrimePredicate.is(k.multiply(30).add(1)));
  }
}
