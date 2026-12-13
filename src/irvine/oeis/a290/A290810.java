package irvine.oeis.a290;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A290810
 * @author Gregory Morse
 */
public class A290810 extends FilterSequence {

  /** Construct the sequence. */
  public A290810() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k.multiply(6).subtract(1))
      && ExactPrimePredicate.is(k.multiply(12).subtract(1))
      && ExactPrimePredicate.is(k.multiply(18).subtract(1)));
  }
}
