package irvine.oeis.a401;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A401925 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A401924(i) = A401924(j), for all i, j &gt;= 1, where A401924(n) = -p if n is a prime power of the form p^k, k &gt;= 1, otherwise A401924(n) is the position of n in A361102, numbers that are not prime powers.
 * @author Gregory Morse
 */
public class A401925 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A401925() {
    super(1, new A401924());
  }
}
