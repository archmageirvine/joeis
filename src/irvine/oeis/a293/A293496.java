package irvine.oeis.a293;

import irvine.math.group.ColoredNecklaceCounts;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A293496 Array read by antidiagonals: T(n,k) = number of chiral pairs of necklaces with n beads using a maximum of k colors.
 * @author Gregory Morse
 */
public class A293496 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A293496() {
    super(1, (n, k) -> ColoredNecklaceCounts.chiralPairs(n, k));
  }
}
