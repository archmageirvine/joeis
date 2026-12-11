package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208797 Number of n-bead necklaces labeled with numbers -n..n allowing reversal, with sum zero and three times sum of squares &lt;= n^2*(n+1).
 * @author Gregory Morse
 */
public class A208797 extends LambdaSequence {

  /** Construct the sequence. */
  public A208797() {
    super(1, n -> EnergyNecklaces.diagonal(Math.toIntExact(n), true));
  }
}
