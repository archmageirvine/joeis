package irvine.oeis.a115;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a018.A018252;

/**
 * A115316 Lexicographically earliest permutation of the natural numbers such that each prime number is followed by exactly two composite numbers.
 * @author Gregory Morse
 */
public class A115316 extends InterleaveSequence {

  /** Construct the sequence. */
  public A115316() {
    this(new A018252());
  }

  private A115316(final Sequence nonprimes) {
    super(1, nonprimes, new A000040(), nonprimes);
  }
}
