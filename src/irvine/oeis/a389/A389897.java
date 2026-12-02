package irvine.oeis.a389;

import irvine.oeis.a007.A007814;
import irvine.oeis.a007.A007949;
import irvine.oeis.a343.A343029;
import irvine.oeis.a343.A343030;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A389897 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A007814(i) = A007814(j), A007949(i) = A007949(j), A343029(i) = A343029(j) and A343030(i) = A343030(j) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A389897 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A389897() {
    super(1, new A007814(), new A007949(), new A343029().skip(1), new A343030().skip(1));
  }
}
