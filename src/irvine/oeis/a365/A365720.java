package irvine.oeis.a365;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A365720 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A365719(i) = A365719(j) for all i, j &gt;= 0, where A365719(n) = A046523(A356867(1+n)).
 * @author Gregory Morse
 */
public class A365720 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A365720() {
    super(0, new A365719());
  }
}
