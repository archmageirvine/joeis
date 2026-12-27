package irvine.oeis.a327;

import irvine.oeis.ColoredCompositionCounts;
import irvine.oeis.ColoredCompositionCounts.Colors;
import irvine.oeis.triangle.LambdaTable;

/**
 * A327673 Number T(n,k) of colored compositions of n using all colors of a k-set such that all parts have different color patterns and the patterns for parts i are sorted and have i colors (in arbitrary order); triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A327673 extends LambdaTable {

  /** Construct the sequence. */
  public A327673() {
    super(0, 0, n -> new Integer[] {0, n}, new ColoredCompositionCounts(Colors.WORD, true)::get);
  }
}
