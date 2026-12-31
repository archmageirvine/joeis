package irvine.oeis.a366;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366791 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A366388(j) = A366388(j) and A366788(i) = A366788(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A366791 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366791() {
    super(1, new A366388(), new A366788().skip());
  }
}
