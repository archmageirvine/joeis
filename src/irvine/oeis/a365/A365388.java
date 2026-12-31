package irvine.oeis.a365;

import irvine.oeis.a334.A334867;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A365388 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A334867(i) = A334867(i) and A365386(j) = A365386(j) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A365388 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A365388() {
    super(1, new A334867(), new A365386());
  }
}
