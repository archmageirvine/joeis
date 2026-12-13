package irvine.oeis.a153;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A153877 Numbers n such that 5n-1 and 5n+1 are both prime.
 * @author Gregory Morse
 */
public class A153877 extends FilterSequence {

  /** Construct the sequence. */
  public A153877() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k.multiply(5).subtract(1))
      && ExactPrimePredicate.is(k.multiply(5).add(1)));
  }
}
