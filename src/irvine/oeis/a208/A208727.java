package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208727 T(n,k)=Number of 2n-bead necklaces labeled with numbers 1..k not allowing reversal, with neighbors differing by exactly 1.
 * @author Gregory Morse
 */
public class A208727 extends LambdaArray {

  /** Construct the sequence. */
  public A208727() {
    super(1, 1, 1, -1, (n, k) -> NecklaceCounts.neighborWalks(2 * n, k, false, false));
  }
}
