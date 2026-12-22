package irvine.oeis.a369;

import irvine.oeis.PartialSumSequence;

/**
 * A369452 Partial sums of A369462, where A369462(n) = number of representations of 12n-1 as a sum (p*q + p*r + q*r) with three odd primes p &lt;= q &lt;= r.
 * @author Gregory Morse
 */
public class A369452 extends PartialSumSequence {

  /** Construct the sequence. */
  public A369452() {
    super(1, new A369462());
  }
}
