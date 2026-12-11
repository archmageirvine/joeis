package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208666 Number of 2n-bead necklaces labeled with numbers 1..n allowing reversal, with neighbors differing by exactly 1.
 * @author Gregory Morse
 */
public class A208666 extends LambdaSequence {

  /** Construct the sequence. */
  public A208666() {
    super(1, n -> NecklaceCounts.neighborWalks(2 * Math.toIntExact(n), Math.toIntExact(n), false, true));
  }
}
