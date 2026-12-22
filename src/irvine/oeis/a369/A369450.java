package irvine.oeis.a369;

import irvine.oeis.PartialSumSequence;

/**
 * A369450 Partial sums of A369460, where A369460(n) = number of representations of 12n-9 as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369450 extends PartialSumSequence {

  /** Construct the sequence. */
  public A369450() {
    super(1, new A369460());
  }
}
