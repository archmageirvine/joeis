package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208596 Number of n-bead necklaces labeled with numbers -7..7 not allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208596 extends LambdaSequence {

  /** Construct the sequence. */
  public A208596() {
    super(1, n -> NecklaceCounts.zeroSum(Math.toIntExact(n), 7, false));
  }
}
