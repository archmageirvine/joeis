package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208717 Number of n-bead necklaces labeled with numbers 1..4 allowing reversal, with no adjacent beads differing by more than 1.
 * @author Gregory Morse
 */
public class A208717 extends LambdaSequence {

  /** Construct the sequence. */
  public A208717() {
    super(1, n -> NecklaceCounts.neighborWalks(Math.toIntExact(n), 4, true, true));
  }
}
