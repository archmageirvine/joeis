package irvine.oeis.a402;

import irvine.oeis.a001.A001065;
import irvine.oeis.a046.A046523;
import irvine.oeis.a306.A306927;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A402601 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A001065(i) = A001065(j), A306927(i) = A306927(j), and A046523(i) = A046523(j), for all i, j &gt;= 1, where A001065(n) is sigma(n)-n, A306927(n) is A001615(n)-n, and A046523(n) is the smallest number with same prime signature as n.
 * @author Gregory Morse
 */
public class A402601 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A402601() {
    super(1, new A001065(), new A306927(), new A046523());
  }
}
