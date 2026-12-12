package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208777 T(n,k) is the number of n-bead necklaces labeled with numbers 1..k not allowing reversal, with no adjacent beads differing by more than 1.
 * @author Gregory Morse
 */
public class A208777 extends LambdaArray {

  /** Construct the sequence. */
  public A208777() {
    super(1, 1, 1, -1, (n, k) -> NecklaceCounts.neighborWalks(n, k, true, false));
  }
}
