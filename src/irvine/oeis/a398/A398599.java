package irvine.oeis.a398;

import irvine.oeis.ForbiddenAdjacentDifferenceSequence;

/**
 * A398599 Number of permutations p of [n] such that |p(i+1)-p(i)| &lt;&gt; 3 for all 1 &lt;= i &lt; n.
 * @author Gregory Morse
 */
public class A398599 extends ForbiddenAdjacentDifferenceSequence {

  /** Construct the sequence. */
  public A398599() {
    super(3, Mode.COLUMN);
  }
}
