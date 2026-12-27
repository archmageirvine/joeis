package irvine.oeis.a327;

import irvine.oeis.ColoredCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A327585 Number of colored compositions using all colors of an n-set such that all parts have different color patterns and the patterns for parts i have i distinct colors in increasing order.
 * @author Gregory Morse
 */
public class A327585 extends LambdaSequence {

  /** Construct the sequence. */
  public A327585() {
    super(0, n -> ColoredCompositionCounts.allWeights(Math.toIntExact(n)));
  }
}
