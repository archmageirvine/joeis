package irvine.oeis.a398;

import irvine.oeis.ForbiddenAdjacentDifferenceSequence;

/**
 * A398631 Number of permutations p of [n+4] such that |p(i+1)-p(i)| &lt;&gt; n for all 1 &lt;= i &lt; n+4.
 * @author Gregory Morse
 */
public class A398631 extends ForbiddenAdjacentDifferenceSequence {

  /** Construct the sequence. */
  public A398631() {
    super(4, Mode.DIAGONAL);
  }
}
