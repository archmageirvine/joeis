package irvine.oeis.a140;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A140547
 * @author Gregory Morse
 */
public class A140547 extends FilterSequence {

  /** Construct the sequence. */
  public A140547() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && !ExactPrimePredicate.is(k.subtract(10))
      && !ExactPrimePredicate.is(k.add(10)));
  }
}
