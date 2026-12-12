package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208807 Number of n-bead necklaces labeled with numbers -1..1 not allowing reversal, with sum zero and three times sum of squares &lt;= n*(1)*(1+1).
 * @author Gregory Morse
 */
public class A208807 extends LambdaSequence {

  /** Construct the sequence. */
  public A208807() {
    super(1, new EnergyNecklaces(1, false)::count);
  }
}
