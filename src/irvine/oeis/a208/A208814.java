package irvine.oeis.a208;

import irvine.math.group.EnergyNecklaces;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208814 T(n,k)=Number of n-bead necklaces labeled with numbers -k..k not allowing reversal, with sum zero and three times sum of squares &lt;= n*k*(k+1).
 * @author Gregory Morse
 */
public class A208814 extends LambdaArray {

  /** Construct the sequence. */
  public A208814() {
    super(1, 1, 1, -1, EnergyNecklaces.array(false));
  }
}
