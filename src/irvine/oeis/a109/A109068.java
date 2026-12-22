package irvine.oeis.a109;

import irvine.oeis.FilterIndexSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006094;
import irvine.oeis.a037.A037165;

/**
 * A109068 Products of two successive primes that can be partitioned in sum of three distinct primes which contain the prime divisors.
 * @author Gregory Morse
 */
public class A109068 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A109068() {
    super(1, new A006094(), new FilterPositionSequence(1, 1, new A037165(), FilterSequence.PRIME));
  }
}
