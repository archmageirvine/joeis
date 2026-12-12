package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208722 Number of 2n-bead necklaces labeled with numbers 1..n not allowing reversal, with neighbors differing by exactly 1.
 * @author Gregory Morse
 */
public class A208722 extends LambdaSequence {

  /** Construct the sequence. */
  public A208722() {
    super(1, n -> NecklaceCounts.neighborWalks(2 * Math.toIntExact(n), Math.toIntExact(n), false, false));
  }
}
