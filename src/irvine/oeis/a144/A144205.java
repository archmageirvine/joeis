package irvine.oeis.a144;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A144205 Fibonacci numbers containing an equal number of odd and even digits.
 * @author Gregory Morse
 */
public class A144205 extends FilterSequence {

  /** Construct the sequence. */
  public A144205() {
    super(1, new A000045(), n -> {
      final String s = n.toString();
      return 2 * s.chars().filter(c -> (c & 1) != 0).count() == s.length();
    });
  }
}
