package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208799 Number of n-bead necklaces labeled with numbers -2..2 allowing reversal, with sum zero and three times sum of squares &lt;= n*(2)*(2+1).
 * @author Gregory Morse
 */
public class A208799 extends LambdaSequence {

  /** Construct the sequence. */
  public A208799() {
    super(1, new EnergyNecklaces(2, true)::count);
  }
}
