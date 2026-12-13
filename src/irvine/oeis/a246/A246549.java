package irvine.oeis.a246;

import irvine.oeis.PrimePowerMergeSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a000.A000040;

/**
 * A246549 Prime powers p^e where p is a prime and e &gt;= 3 (prime powers without 1, the primes, or the squares of primes).
 * @author Gregory Morse
 */
public class A246549 extends PrimePowerMergeSequence {

  /** Construct the sequence. */
  public A246549() {
    super(new A000040(), new A000027().skip(2));
  }
}
