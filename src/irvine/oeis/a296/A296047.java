package irvine.oeis.a296;

import irvine.oeis.WeightedBinomialProductSequence;

/**
 * A296047 Expansion of Product_{k&gt;=1} ((1 + x^(2*k-1))/(1 + x^(2*k)))^k.
 * @author Gregory Morse
 */
public class A296047 extends WeightedBinomialProductSequence {

  /** Construct the sequence. */
  public A296047() {
    super(k -> (k & 1) == 0 ? -k / 2 : (k + 1L) / 2, true);
  }
}
