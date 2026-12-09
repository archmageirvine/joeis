package irvine.oeis.a366;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366893 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A366892(i) = A366892(j) for all i, j &gt;= 0.
 * i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A366893 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366893() {
    super(0, new A366892());
  }
}
