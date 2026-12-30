package irvine.oeis.a324;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A324292 Lexicographically earliest sequence such that a(i) = a(j) =&gt; A324291(i) = A324291(j) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A324292 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A324292() {
    super(1, new A324291());
  }
}
