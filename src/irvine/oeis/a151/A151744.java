package irvine.oeis.a151;

import irvine.oeis.FilterSequence;
import irvine.oeis.IntersectionSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A151744 Primes which are the sum of two, three, four and five consecutive composite numbers.
 * @author Gregory Morse
 */
public class A151744 extends FilterSequence {

  /** Construct the sequence. */
  public A151744() {
    super(1, new IntersectionSequence(new IntersectionSequence(new FixedWindowSums(new A002808(), 2), new FixedWindowSums(new A002808(), 3)), new FixedWindowSums(new A002808(), 4), new FixedWindowSums(new A002808(), 5)), k -> k.isProbablePrime());
  }
}
