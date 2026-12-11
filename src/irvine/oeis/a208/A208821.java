package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208821 Number of n-bead necklaces labeled with numbers -4..4 allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208821 extends LambdaSequence {

  /** Construct the sequence. */
  public A208821() {
    super(1, n -> NecklaceCounts.zeroSum(Math.toIntExact(n), 4, true));
  }
}
