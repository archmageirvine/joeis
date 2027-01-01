package irvine.oeis.a144;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000032;

/**
 * A144833 Lucas numbers with an equal number of odd and even digits.
 * @author Gregory Morse
 */
public class A144833 extends FilterSequence {

  /** Construct the sequence. */
  public A144833() {
    super(1, new A000032(), n -> {
      final String s = n.toString();
      return 2 * s.chars().filter(c -> (c & 1) != 0).count() == s.length();
    });
  }
}
