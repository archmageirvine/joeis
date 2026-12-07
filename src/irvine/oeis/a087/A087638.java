package irvine.oeis.a087;

import irvine.oeis.PartialSumSequence;

/**
 * A087638 Number of lunar primes with &lt;= n digits.
 * @author Sean A. Irvine
 */
public class A087638 extends PartialSumSequence {

  /** Construct the sequence. */
  public A087638() {
    super(1, new A087636());
  }
}

