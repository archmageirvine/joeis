package irvine.oeis.a327;

import irvine.oeis.WeightedBinomialProductSequence;

/**
 * A327066 Expansion of Product_{k&gt;=1} (Product_{j=1..k} 1/(1 - x^(k*j))^j).
 * @author Gregory Morse
 */
public class A327066 extends WeightedBinomialProductSequence {

  /** Construct the sequence. */
  public A327066() {
    super(k -> pairSum(k, PairWeight.SMALLER), false);
  }
}
