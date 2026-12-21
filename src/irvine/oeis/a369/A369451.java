package irvine.oeis.a369;

import irvine.oeis.PartialSumSequence;

/**
 * A369451 Partial sums of A369461, where A369461(n) = number of representations of 12n-5 as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369451 extends PartialSumSequence {

  /** Construct the sequence. */
  public A369451() {
    super(1, new A369461());
  }
}
