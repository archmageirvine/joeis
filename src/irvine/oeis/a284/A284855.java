package irvine.oeis.a284;

import irvine.math.group.ColoredNecklaceCounts;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A284855 Array read by antidiagonals: T(n,k) = number of necklaces with n beads and k colors that are the same when turned over.
 * @author Gregory Morse
 */
public class A284855 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A284855() {
    super(1, (n, k) -> ColoredNecklaceCounts.achiral(n, k));
  }
}
