package irvine.oeis.a366;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366880 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A366879(i) = A366879(j) for all i, j &gt;= 0.
 * i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A366880 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366880() {
    super(0, new A366879());
  }
}
