package irvine.oeis.a230;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A230223
 * @author Gregory Morse
 */
public class A230223 extends FilterSequence {

  /** Construct the sequence. */
  public A230223() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(3).subtract(4))
      && ExactPrimePredicate.is(k.multiply(3).subtract(10))
      && ExactPrimePredicate.is(k.multiply(3).subtract(14)));
  }
}
