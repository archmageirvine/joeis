package irvine.oeis.a296;

import irvine.oeis.WeightedBinomialProductSequence;

/**
 * A296046 Expansion of Product_{k&gt;=1} ((1 - x^(2*k))/(1 - x^(2*k-1)))^k.
 * @author Gregory Morse
 */
public class A296046 extends WeightedBinomialProductSequence {

  /** Construct the sequence. */
  public A296046() {
    super(k -> (k & 1) == 0 ? -k / 2 : (k + 1L) / 2, false);
  }
}
