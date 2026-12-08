package irvine.oeis.a327;

import irvine.oeis.WeightedBinomialProductSequence;

/**
 * A327067 Expansion of Product_{k&gt;=1} (Product_{j=1..k} 1/(1 - x^(k*j))^k).
 * @author Gregory Morse
 */
public class A327067 extends WeightedBinomialProductSequence {

  /** Construct the sequence. */
  public A327067() {
    super(k -> pairSum(k, PairWeight.LARGER), false);
  }
}
