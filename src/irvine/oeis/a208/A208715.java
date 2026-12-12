package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208715 Number of n-bead necklaces labeled with numbers 1..n allowing reversal, with no adjacent beads differing by more than 1.
 * @author Gregory Morse
 */
public class A208715 extends LambdaSequence {

  /** Construct the sequence. */
  public A208715() {
    super(1, n -> NecklaceCounts.neighborWalks(Math.toIntExact(n), Math.toIntExact(n), true, true));
  }
}
