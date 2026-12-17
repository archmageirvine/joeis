package irvine.oeis.a276;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a000.A000169;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A276455 Primes of the form Sum_{k=1..n} k^(k-1).
 * @author Georg Fischer
 */
public class A276455 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A276455() {
    super(new PartialSumSequence(1, new A000169()));
  }
}
