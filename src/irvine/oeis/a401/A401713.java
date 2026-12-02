package irvine.oeis.a401;

import irvine.oeis.a046.A046523;
import irvine.oeis.a055.A055881;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A401713 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(i) = A046523(j) and A055881(i) = A055881(j), for all i, j &gt;= 1, where A046523(n) is the smallest number with same prime signature as n, and A055881(n) is the largest m such that m! divides n.
 * @author Gregory Morse
 */
public class A401713 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A401713() {
    super(1, new A046523(), new A055881());
  }
}
