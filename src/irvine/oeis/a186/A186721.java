package irvine.oeis.a186;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A186721 Numbers n such that n, 4n + 1 and 6n + 1 are all prime.
 * @author Gregory Morse
 */
public class A186721 extends FilterSequence {

  /** Construct the sequence. */
  public A186721() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(4).add(1))
      && ExactPrimePredicate.is(k.multiply(6).add(1)));
  }
}
