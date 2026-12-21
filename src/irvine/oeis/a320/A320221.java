package irvine.oeis.a320;

import irvine.oeis.FilterSequence;

/**
 * A320221 Irregular triangle where T(n,k) is the number of unlabeled series-reduced rooted trees with n leaves in which every leaf is at height k, (n&gt;=1, min(1,n-1) &lt;= k &lt;= log_2(n)).
 * @author Gregory Morse
 */
public class A320221 extends FilterSequence {

  /** Construct the sequence. */
  public A320221() {
    super(1, new A320179(), NONZERO);
  }
}
