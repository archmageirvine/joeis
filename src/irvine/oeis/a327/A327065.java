package irvine.oeis.a327;

import irvine.oeis.WeightedBinomialProductSequence;

/**
 * A327065 Expansion of Product_{k&gt;=1} (Product_{j=1..k} (1 + x^(k*j))^(k*j)).
 * @author Gregory Morse
 */
public class A327065 extends WeightedBinomialProductSequence {

  /** Construct the sequence. */
  public A327065() {
    super(k -> pairSum(k, PairWeight.PRODUCT), true);
  }
}
