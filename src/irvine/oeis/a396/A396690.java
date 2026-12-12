package irvine.oeis.a396;

import irvine.oeis.ForbiddenAdjacentDifferenceSequence;

/**
 * A396690 Number of permutations p of [n+2] such that |p(i+1)-p(i)| &lt;&gt; n for all 1 &lt;= i &lt; n+2.
 * @author Gregory Morse
 */
public class A396690 extends ForbiddenAdjacentDifferenceSequence {

  /** Construct the sequence. */
  public A396690() {
    super(2, Mode.DIAGONAL);
  }
}
