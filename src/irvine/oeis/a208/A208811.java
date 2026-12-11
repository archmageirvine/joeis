package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208811 Number of n-bead necklaces labeled with numbers -5..5 not allowing reversal, with sum zero and three times sum of squares &lt;= n*(5)*(5+1).
 * @author Gregory Morse
 */
public class A208811 extends LambdaSequence {

  /** Construct the sequence. */
  public A208811() {
    super(1, new EnergyNecklaces(5, false)::count);
  }
}
