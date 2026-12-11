package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208803 Number of n-bead necklaces labeled with numbers -6..6 allowing reversal, with sum zero and three times sum of squares &lt;= n*(6)*(6+1).
 * @author Gregory Morse
 */
public class A208803 extends LambdaSequence {

  /** Construct the sequence. */
  public A208803() {
    super(1, new EnergyNecklaces(6, true)::count);
  }
}
