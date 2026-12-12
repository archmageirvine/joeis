package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208725 Number of 2n-bead necklaces labeled with numbers 1..6 not allowing reversal, with neighbors differing by exactly 1.
 * @author Gregory Morse
 */
public class A208725 extends LambdaSequence {

  /** Construct the sequence. */
  public A208725() {
    super(1, n -> NecklaceCounts.neighborWalks(2 * Math.toIntExact(n), 6, false, false));
  }
}
