package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208798 Number of n-bead necklaces labeled with numbers -1..1 allowing reversal, with sum zero and three times sum of squares &lt;= n*(1)*(1+1).
 * @author Gregory Morse
 */
public class A208798 extends LambdaSequence {

  /** Construct the sequence. */
  public A208798() {
    super(1, new EnergyNecklaces(1, true)::count);
  }
}
