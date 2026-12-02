package irvine.oeis.a401;

import irvine.oeis.a003.A003557;
import irvine.oeis.a046.A046523;
import irvine.oeis.a053.A053669;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A401720 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(i) = A046523(j), A003557(i) = A003557(j) and A053669(i) = A053669(j), for all i, j &gt;= 1, where A046523(n) is the smallest number with same prime signature as n, A003557(n) is n divided by its squarefree kernel, and A053669(n) is the smallest prime not dividing n.
 * @author Gregory Morse
 */
public class A401720 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A401720() {
    super(1, new A046523(), new A003557(), new A053669());
  }
}
