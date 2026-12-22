package irvine.oeis.a321;

import irvine.math.group.ColoredNecklaceCounts;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A321791 Table read by descending antidiagonals: T(n,k) is the number of unoriented cycles (bracelets) of length n using up to k available colors.
 * @author Gregory Morse
 */
public class A321791 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A321791() {
    super(0, (n, k) -> ColoredNecklaceCounts.bracelets(n, k));
  }
}
