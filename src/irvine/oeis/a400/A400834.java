package irvine.oeis.a400;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A400834 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A400833(i) = A400833(j), for all i, j &gt;= 1, where A400833(n) = Product_{d|n, d squarefree} A276086(A400173(n/d)).
 * @author Gregory Morse
 */
public class A400834 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A400834() {
    super(1, new A400833());
  }
}
