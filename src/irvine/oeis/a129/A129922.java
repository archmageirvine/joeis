package irvine.oeis.a129;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A129922 Number of 3-Carlitz compositions of n (or, more generally p-Carlitz compositions, p &gt; 1), i.e., words b_1^{i_1}b_2^{i_2}...b_k^{i_k} such that the b_j's and i_j's are positive integers for which Sum_{j=1..k} i_j * b_j = n and, for all j, i_j &lt; p and if b_j = b_(j+1) then i_j + i_(j+1) is not equal to p.
 * @author Sean A. Irvine
 */
public class A129922 extends GfSequence {

  /** Construct the sequence. */
  public A129922() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), Series.createSum("x^k/(1-x^k) - 3*x^(k*3)/(1-x^(k*3))", 1))));
  }
}
