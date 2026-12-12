package irvine.oeis.a398;

import irvine.oeis.ForbiddenAdjacentDifferenceSequence;

/**
 * A398632 Number of permutations p of [n+5] such that |p(i+1)-p(i)| &lt;&gt; n for all 1 &lt;= i &lt; n+5.
 * @author Gregory Morse
 */
public class A398632 extends ForbiddenAdjacentDifferenceSequence {

  /** Construct the sequence. */
  public A398632() {
    super(5, Mode.DIAGONAL);
  }
}
