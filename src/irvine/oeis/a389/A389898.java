package irvine.oeis.a389;

import irvine.oeis.a126.A126760;
import irvine.oeis.a343.A343029;
import irvine.oeis.a343.A343030;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A389898 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A126760(i) = A126760(j), A343029(i) = A343029(j) and A343030(i) = A343030(j) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A389898 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A389898() {
    super(1, new A126760().skip(1), new A343029().skip(1), new A343030().skip(1));
  }
}
