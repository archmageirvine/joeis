package irvine.oeis.a402;

import irvine.oeis.a001.A001065;
import irvine.oeis.a034.A034460;
import irvine.oeis.a046.A046523;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A402600 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A001065(i) = A001065(j), A034460(i) = A034460(j) and A046523(i) = A046523(j) for all i, j &gt;= 1, where A001065(n) = sigma(n)-n, A034460 = usigma(n)-n, and A046523(n) is the smallest number with same prime signature as n.
 * @author Gregory Morse
 */
public class A402600 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A402600() {
    super(1, new A001065(), new A034460(), new A046523());
  }
}
