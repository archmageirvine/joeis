package irvine.oeis.a127;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A127430
 * @author Gregory Morse
 */
public class A127430 extends FilterSequence {

  /** Construct the sequence. */
  public A127430() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(6).subtract(5))
      && ExactPrimePredicate.is(k.multiply(6).add(5)));
  }
}
