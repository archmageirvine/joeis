package irvine.oeis.a400;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A400832 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A400831(i) = A400831(j), for all i, j &gt;= 1, where A400831(n) = Product_{d|n} A276086(A300251(d)).
 * @author Gregory Morse
 */
public class A400832 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A400832() {
    super(1, new A400831());
  }
}
