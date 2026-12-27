package irvine.oeis.a327;

import irvine.oeis.ColoredCompositionCounts;
import irvine.oeis.ColoredCompositionCounts.Colors;
import irvine.oeis.triangle.LambdaTable;

/**
 * A327583 Number T(n,k) of colored compositions of n using all colors of a k-set such that all parts have different color patterns and the patterns for parts i have i distinct colors in increasing order; triangle T(n,k), n&gt;=0, min(j:A001787(j)&gt;=n)&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A327583 extends LambdaTable {

  /** Construct the sequence. */
  public A327583() {
    super(0, 0, n -> new Integer[] {ColoredCompositionCounts.firstColumn(n), n}, new ColoredCompositionCounts(Colors.STRICT, false)::get);
  }
}
