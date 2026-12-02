package irvine.oeis.a402;

import irvine.oeis.a001.A001065;
import irvine.oeis.a306.A306927;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A402602 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A001065(i) = A001065(j) and A306927(i) = A306927(j), for all i, j &gt;= 1, where A001065(n) is sigma(n)-n and A306927(n) is psi(n)-n, with psi = A001615.
 * @author Gregory Morse
 */
public class A402602 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A402602() {
    super(1, new A001065(), new A306927());
  }
}
