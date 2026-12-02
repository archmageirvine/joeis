package irvine.oeis.a380;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A380460 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A380459(i) = A380459(j), for all i, j &gt;= 1, where A380459(n) = Product_{d|n} A276086(d)^A349394(n/d).
 * @author Gregory Morse
 */
public class A380460 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A380460() {
    super(1, new A380459());
  }
}
