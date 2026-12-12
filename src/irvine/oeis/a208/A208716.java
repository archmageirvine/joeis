package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208716 Number of n-bead necklaces labeled with numbers 1..3 allowing reversal, with no adjacent beads differing by more than 1.
 * @author Gregory Morse
 */
public class A208716 extends LambdaSequence {

  /** Construct the sequence. */
  public A208716() {
    super(1, n -> NecklaceCounts.neighborWalks(Math.toIntExact(n), 3, true, true));
  }
}
