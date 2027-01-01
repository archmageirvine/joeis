package irvine.oeis.a287;

import irvine.oeis.PairSumSequence;
import irvine.oeis.a002.A002385;

/**
 * A287961 Numbers that are the sum of two palindromic primes (A002385).
 * @author Gregory Morse
 */
public class A287961 extends PairSumSequence {

  /** Construct the sequence. */
  public A287961() {
    super(new A002385());
  }
}
