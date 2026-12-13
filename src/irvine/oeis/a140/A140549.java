package irvine.oeis.a140;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A140549
 * @author Gregory Morse
 */
public class A140549 extends FilterSequence {

  /** Construct the sequence. */
  public A140549() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && !ExactPrimePredicate.is(k.subtract(22))
      && !ExactPrimePredicate.is(k.add(22)));
  }
}
