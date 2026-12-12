package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208802 Number of n-bead necklaces labeled with numbers -5..5 allowing reversal, with sum zero and three times sum of squares &lt;= n*(5)*(5+1).
 * @author Gregory Morse
 */
public class A208802 extends LambdaSequence {

  /** Construct the sequence. */
  public A208802() {
    super(1, new EnergyNecklaces(5, true)::count);
  }
}
