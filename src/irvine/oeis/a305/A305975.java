package irvine.oeis.a305;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A305975 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A305974(i) = A305974(j), for all i, j &gt;= 1, where A305974(1) = 1; and for n &gt; 1, if n = p^k for some prime p and exponent k &gt;= 1, then A305974(n) = -k, otherwise A305974(n) is the position of n in A361102, numbers that are not prime powers.
 * @author Gregory Morse
 */
public class A305975 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305975() {
    super(1, new A305974());
  }
}
