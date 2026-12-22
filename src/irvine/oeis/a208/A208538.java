package irvine.oeis.a208;

import irvine.math.group.ColoredNecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208538 Number of n-bead necklaces of n colors allowing reversal, with no adjacent beads having the same color.
 * @author Gregory Morse
 */
public class A208538 extends LambdaSequence {

  /** Construct the sequence. */
  public A208538() {
    super(1, n -> ColoredNecklaceCounts.properBracelets(Math.toIntExact(n), n));
  }
}
