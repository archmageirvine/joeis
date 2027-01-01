package irvine.oeis.a136;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A136340 Fibonacci numbers where every digit is a prime.
 * @author Gregory Morse
 */
public class A136340 extends FilterSequence {

  /** Construct the sequence. */
  public A136340() {
    super(1, new A000045(), k -> k.toString().chars().allMatch(d -> d == '2' || d == '3' || d == '5' || d == '7'));
  }
}
