package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208808 Number of n-bead necklaces labeled with numbers -2..2 not allowing reversal, with sum zero and three times sum of squares &lt;= n*(2)*(2+1).
 * @author Gregory Morse
 */
public class A208808 extends LambdaSequence {

  /** Construct the sequence. */
  public A208808() {
    super(1, new EnergyNecklaces(2, false)::count);
  }
}
