package irvine.oeis.a212;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A212192 Triangular numbers that are the sum of exactly three distinct powers of 2.
 * @author Gregory Morse
 */
public class A212192 extends FilterSequence {

  /** Construct the sequence. */
  public A212192() {
    super(1, new A000217(), n -> n.bitCount() == 3);
  }
}
