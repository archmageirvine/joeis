package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208805 T(n,k) = number of n-bead necklaces labeled with numbers -k..k allowing reversal, with sum zero and three times sum of squares &lt;= n*k*(k+1).
 * @author Gregory Morse
 */
public class A208805 extends LambdaArray {

  /** Construct the sequence. */
  public A208805() {
    super(1, 1, 1, -1, EnergyNecklaces.array(true));
  }
}
