package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208721 T(n,k) = number of n-bead necklaces labeled with numbers 1..k allowing reversal, with no adjacent beads differing by more than 1.
 * @author Gregory Morse
 */
public class A208721 extends LambdaArray {

  /** Construct the sequence. */
  public A208721() {
    super(1, 1, 1, -1, (n, k) -> NecklaceCounts.neighborWalks(n, k, true, true));
  }
}
