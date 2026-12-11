package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208597 T(n,k) = number of n-bead necklaces labeled with numbers -k..k not allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208597 extends LambdaArray {

  /** Construct the sequence. */
  public A208597() {
    super(1, 1, 1, -1, (n, k) -> NecklaceCounts.zeroSum(n, k, false));
  }
}
