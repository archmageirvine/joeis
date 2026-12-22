package irvine.oeis.a208;

import irvine.math.group.ColoredNecklaceCounts;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A208544 T(n,k) = Number of n-bead necklaces of k colors allowing reversal, with no adjacent beads having the same color.
 * @author Gregory Morse
 */
public class A208544 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A208544() {
    super(1, (n, k) -> ColoredNecklaceCounts.properBracelets(n, k));
  }
}
