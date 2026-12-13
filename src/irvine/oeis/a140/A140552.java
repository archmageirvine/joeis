package irvine.oeis.a140;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A140552
 * @author Gregory Morse
 */
public class A140552 extends FilterSequence {

  /** Construct the sequence. */
  public A140552() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && !ExactPrimePredicate.is(k.subtract(34))
      && !ExactPrimePredicate.is(k.add(34)));
  }
}
