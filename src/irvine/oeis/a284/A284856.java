package irvine.oeis.a284;

import irvine.math.group.ColoredNecklaceCounts;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A284856 Array read by antidiagonals: T(n,k) = number of aperiodic necklaces (Lyndon words) with n beads and k colors that are the same when turned over.
 * @author Gregory Morse
 */
public class A284856 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A284856() {
    super(1, (n, k) -> ColoredNecklaceCounts.aperiodicAchiral(n, k));
  }
}
