package irvine.oeis.a103;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A103802
 * @author Gregory Morse
 */
public class A103802 extends FilterSequence {

  /** Construct the sequence. */
  public A103802() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).subtract(9))
      && ExactPrimePredicate.is(k.multiply(2).add(9)));
  }
}
