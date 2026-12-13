package irvine.oeis.a397;

import irvine.oeis.ForbiddenAdjacentDifferenceSequence;

/**
 * A397570 Number of permutations p of [n+3] such that |p(i+1)-p(i)| &lt;&gt; n for all 1 &lt;= i &lt; n+3.
 * @author Gregory Morse
 */
public class A397570 extends ForbiddenAdjacentDifferenceSequence {

  /** Construct the sequence. */
  public A397570() {
    super(3, Mode.DIAGONAL);
  }
}
