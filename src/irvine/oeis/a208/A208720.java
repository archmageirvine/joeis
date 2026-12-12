package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208720 Number of n-bead necklaces labeled with numbers 1..7 allowing reversal, with no adjacent beads differing by more than 1.
 * @author Gregory Morse
 */
public class A208720 extends LambdaSequence {

  /** Construct the sequence. */
  public A208720() {
    super(1, n -> NecklaceCounts.neighborWalks(Math.toIntExact(n), 7, true, true));
  }
}
