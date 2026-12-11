package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208810 Number of n-bead necklaces labeled with numbers -4..4 not allowing reversal, with sum zero and three times sum of squares &lt;= n*(4)*(4+1).
 * @author Gregory Morse
 */
public class A208810 extends LambdaSequence {

  /** Construct the sequence. */
  public A208810() {
    super(1, new EnergyNecklaces(4, false)::count);
  }
}
