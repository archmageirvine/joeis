package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208825 T(n,k) is the number of n-bead necklaces labeled with numbers -k..k allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208825 extends LambdaArray {

  /** Construct the sequence. */
  public A208825() {
    super(1, 1, 1, -1, (n, k) -> NecklaceCounts.zeroSum(n, k, true));
  }
}
