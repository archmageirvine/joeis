package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208723 Number of 2n-bead necklaces labeled with numbers 1..4 not allowing reversal, with neighbors differing by exactly 1.
 * @author Gregory Morse
 */
public class A208723 extends LambdaSequence {

  /** Construct the sequence. */
  public A208723() {
    super(1, n -> NecklaceCounts.neighborWalks(2 * Math.toIntExact(n), 4, false, false));
  }
}
