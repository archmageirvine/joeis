package irvine.oeis.a208;

import irvine.math.group.ColoredNecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208543 Number of n-bead necklaces of 7 colors allowing reversal, with no adjacent beads having the same color.
 * @author Gregory Morse
 */
public class A208543 extends LambdaSequence {

  /** Construct the sequence. */
  public A208543() {
    super(1, n -> ColoredNecklaceCounts.properBracelets(Math.toIntExact(n), 7));
  }
}
