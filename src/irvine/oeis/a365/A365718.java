package irvine.oeis.a365;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A365718 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A365717(i) = A365717(j) for all i, j &gt;= 0, where A365717(n) = A348717(A356867(1+n)).
 * @author Gregory Morse
 */
public class A365718 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A365718() {
    super(0, new A365717());
  }
}
