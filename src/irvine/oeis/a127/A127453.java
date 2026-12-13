package irvine.oeis.a127;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A127453
 * @author Gregory Morse
 */
public class A127453 extends FilterSequence {

  /** Construct the sequence. */
  public A127453() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(6).subtract(13))
      && ExactPrimePredicate.is(k.multiply(6).add(13)));
  }
}
