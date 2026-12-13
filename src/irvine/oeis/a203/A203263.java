package irvine.oeis.a203;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A203263
 * @author Gregory Morse
 */
public class A203263 extends FilterSequence {

  /** Construct the sequence. */
  public A203263() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(29).add(14))
      && ExactPrimePredicate.is(k.multiply(41).add(20)));
  }
}
