package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208823 Number of n-bead necklaces labeled with numbers -6..6 allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208823 extends LambdaSequence {

  /** Construct the sequence. */
  public A208823() {
    super(1, n -> NecklaceCounts.zeroSum(Math.toIntExact(n), 6, true));
  }
}
