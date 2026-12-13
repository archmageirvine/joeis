package irvine.oeis.a398;

import irvine.oeis.ForbiddenAdjacentDifferenceSequence;

/**
 * A398634 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) is the number of permutations p of [n] such that |p(i+1)-p(i)| &lt;&gt;  k for all 1 &lt;= i &lt; n.
 * @author Gregory Morse
 */
public class A398634 extends ForbiddenAdjacentDifferenceSequence {

  /** Construct the sequence. */
  public A398634() {
    super(0, Mode.ARRAY);
  }
}
