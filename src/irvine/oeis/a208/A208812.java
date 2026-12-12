package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208812 Number of n-bead necklaces labeled with numbers -6..6 not allowing reversal, with sum zero and three times sum of squares &lt;= n*(6)*(6+1).
 * @author Gregory Morse
 */
public class A208812 extends LambdaSequence {

  /** Construct the sequence. */
  public A208812() {
    super(1, new EnergyNecklaces(6, false)::count);
  }
}
