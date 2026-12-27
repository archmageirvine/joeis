package irvine.oeis.a327;

import irvine.oeis.ColoredCompositionCounts;
import irvine.oeis.ColoredCompositionCounts.Colors;
import irvine.oeis.triangle.LambdaTable;

/**
 * A327245 Number T(n,k) of colored compositions of n using all colors of a k-set such that all parts have different color patterns and the patterns for parts i have i colors in (weakly) increasing order; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A327245 extends LambdaTable {

  /** Construct the sequence. */
  public A327245() {
    super(0, 0, n -> new Integer[] {0, n}, new ColoredCompositionCounts(Colors.WEAK, false)::get);
  }
}
