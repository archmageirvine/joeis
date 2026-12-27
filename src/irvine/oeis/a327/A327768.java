package irvine.oeis.a327;

import irvine.oeis.ColoredCompositionCounts;
import irvine.oeis.ColoredCompositionCounts.Colors;
import irvine.oeis.LambdaSequence;

/**
 * A327768 Number of colored compositions of n using all colors of a 2-set such that all parts have different color patterns and the patterns for parts i are sorted and have i colors (in arbitrary order).
 * @author Gregory Morse
 */
public class A327768 extends LambdaSequence {

  private A327768(final ColoredCompositionCounts counts) {
    super(0, n -> counts.get(Math.toIntExact(n), 2));
  }

  /** Construct the sequence. */
  public A327768() {
    this(new ColoredCompositionCounts(Colors.WORD, true));
  }
}
