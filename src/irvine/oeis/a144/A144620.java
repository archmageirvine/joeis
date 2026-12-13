package irvine.oeis.a144;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A144620 Numbers k such that k and 19*k + 8 are both prime.
 * @author Gregory Morse
 */
public class A144620 extends FilterSequence {

  /** Construct the sequence. */
  public A144620() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(19).add(8)));
  }
}
