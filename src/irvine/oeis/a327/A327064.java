package irvine.oeis.a327;

import irvine.oeis.WeightedBinomialProductSequence;

/**
 * A327064 Expansion of Product_{k&gt;=1} (Product_{j=1..k} (1 + x^(k*j))^k).
 * @author Gregory Morse
 */
public class A327064 extends WeightedBinomialProductSequence {

  /** Construct the sequence. */
  public A327064() {
    super(k -> pairSum(k, PairWeight.LARGER), true);
  }
}
