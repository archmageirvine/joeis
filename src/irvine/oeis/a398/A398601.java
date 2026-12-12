package irvine.oeis.a398;

import irvine.oeis.ForbiddenAdjacentDifferenceSequence;

/**
 * A398601 Number of permutations p of [n] such that |p(i+1)-p(i)| &lt;&gt; 5 for all 1 &lt;= i &lt; n.
 * @author Gregory Morse
 */
public class A398601 extends ForbiddenAdjacentDifferenceSequence {

  /** Construct the sequence. */
  public A398601() {
    super(5, Mode.COLUMN);
  }
}
