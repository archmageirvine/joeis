package irvine.oeis.a366;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366805 Lexicographically  earliest infinite sequence such that a(i) = a(j) =&gt; A366803(i) = A366803(j) for all i, j &gt;= 0.
 * i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A366805 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366805() {
    super(0, new A366803());
  }
}
