package irvine.oeis.a324;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A324203 Lexicographically earliest sequence such that a(i) = a(j) =&gt; A324202(i) = A324202(j) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A324203 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A324203() {
    super(1, new A324202());
  }
}
