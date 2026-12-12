package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208813 Number of n-bead necklaces labeled with numbers -7..7 not allowing reversal, with sum zero and three times sum of squares &lt;= n*(7)*(7+1).
 * @author Gregory Morse
 */
public class A208813 extends LambdaSequence {

  /** Construct the sequence. */
  public A208813() {
    super(1, new EnergyNecklaces(7, false)::count);
  }
}
