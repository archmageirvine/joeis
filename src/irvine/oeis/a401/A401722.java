package irvine.oeis.a401;

import irvine.oeis.a001.A001065;
import irvine.oeis.a034.A034460;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A401722 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A001065(i) = A001065(j) and A034460(i) = A034460(j), for all i, j &gt;= 1, where A001065(n) is sigma(n)-n, and A034460(n) is usigma(n)-n.
 * @author Gregory Morse
 */
public class A401722 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A401722() {
    super(1, new A001065(), new A034460());
  }
}
