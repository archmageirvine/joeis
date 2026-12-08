package irvine.oeis.a393;

import irvine.oeis.WeightedBinomialProductSequence;

/**
 * A393565 Expansion of Product_{i&gt;=1, j&gt;=0} (1 + x^(i * 8^j)).
 * @author Gregory Morse
 */
public class A393565 extends WeightedBinomialProductSequence {

  /** Construct the sequence. */
  public A393565() {
    super(k -> 1 + Integer.numberOfTrailingZeros(k) / 3, true);
  }
}
