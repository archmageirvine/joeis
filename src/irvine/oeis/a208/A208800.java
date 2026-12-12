package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208800 Number of n-bead necklaces labeled with numbers -3..3 allowing reversal, with sum zero and three times sum of squares &lt;= n*(3)*(3+1).
 * @author Gregory Morse
 */
public class A208800 extends LambdaSequence {

  /** Construct the sequence. */
  public A208800() {
    super(1, new EnergyNecklaces(3, true)::count);
  }
}
