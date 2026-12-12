package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208818 Number of n-bead necklaces labeled with numbers -1..1 allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208818 extends LambdaSequence {

  /** Construct the sequence. */
  public A208818() {
    super(1, n -> NecklaceCounts.zeroSum(Math.toIntExact(n), 1, true));
  }
}
