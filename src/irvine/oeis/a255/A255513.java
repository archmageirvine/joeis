package irvine.oeis.a255;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A255513 Numbers k such that 24*k+13, 72*k+37 and 192*k+97 are all prime.
 * @author Gregory Morse
 */
public class A255513 extends FilterSequence {

  /** Construct the sequence. */
  public A255513() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k.multiply(24).add(13))
      && ExactPrimePredicate.is(k.multiply(72).add(37))
      && ExactPrimePredicate.is(k.multiply(192).add(97)));
  }
}
