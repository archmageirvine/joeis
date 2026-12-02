package irvine.oeis.a401;

import irvine.oeis.a034.A034460;
import irvine.oeis.a325.A325313;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A401721 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A034460(i) = A034460(j) and A325313(i) = A325313(j), for all i, j &gt;= 1, where A034460(n) is usigma(n)-n, and A325313(n) is (the sum of squarefree divisors of n)-n.
 * @author Gregory Morse
 */
public class A401721 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A401721() {
    super(1, new A034460(), new A325313());
  }
}
