package irvine.oeis.a255;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A255512 Numbers k such that 60*k+41, 90*k+61 and 150*k+101 are all prime.
 * @author Gregory Morse
 */
public class A255512 extends FilterSequence {

  /** Construct the sequence. */
  public A255512() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k.multiply(60).add(41))
      && ExactPrimePredicate.is(k.multiply(90).add(61))
      && ExactPrimePredicate.is(k.multiply(150).add(101)));
  }
}
