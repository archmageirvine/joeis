package irvine.oeis.a336;

import irvine.oeis.LambdaSequence;

/**
 * A336530 Number of triples of divisors d_i &lt; d_j &lt; d_k of n such that gcd(d_i, d_j, d_k) &gt; 1.
 * @author Gregory Morse
 */
public class A336530 extends LambdaSequence {

  /** Construct the sequence. */
  public A336530() {
    super(1, n -> A336432.count(n, 3));
  }
}
