package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208593 Number of n-bead necklaces labeled with numbers -4..4 not allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208593 extends LambdaSequence {

  /** Construct the sequence. */
  public A208593() {
    super(1, n -> NecklaceCounts.zeroSum(Math.toIntExact(n), 4, false));
  }
}
