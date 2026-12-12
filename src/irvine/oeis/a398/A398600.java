package irvine.oeis.a398;

import irvine.oeis.ForbiddenAdjacentDifferenceSequence;

/**
 * A398600 Number of permutations p of [n] such that |p(i+1)-p(i)| &lt;&gt; 4 for all 1 &lt;= i &lt; n.
 * @author Gregory Morse
 */
public class A398600 extends ForbiddenAdjacentDifferenceSequence {

  /** Construct the sequence. */
  public A398600() {
    super(4, Mode.COLUMN);
  }
}
