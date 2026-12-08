package irvine.oeis.a327;

import irvine.oeis.WeightedBinomialProductSequence;

/**
 * A327063 Expansion of Product_{k&gt;=1} (Product_{j=1..k} (1 + x^(k*j))^j).
 * @author Gregory Morse
 */
public class A327063 extends WeightedBinomialProductSequence {

  /** Construct the sequence. */
  public A327063() {
    super(k -> pairSum(k, PairWeight.SMALLER), true);
  }
}
