package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208671 T(n,k) = number of 2n-bead necklaces labeled with numbers 1..k allowing reversal, with neighbors differing by exactly 1.
 * @author Gregory Morse
 */
public class A208671 extends LambdaArray {

  /** Construct the sequence. */
  public A208671() {
    super(1, 1, 1, -1, (n, k) -> NecklaceCounts.neighborWalks(2 * n, k, false, true));
  }
}
