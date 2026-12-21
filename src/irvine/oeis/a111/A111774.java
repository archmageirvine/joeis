package irvine.oeis.a111;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A111774 Numbers that can be written as a sum of at least three consecutive positive integers.
 * @author Gregory Morse
 */
public class A111774 extends FilterSequence {

  /** Construct the sequence. */
  public A111774() {
    super(1, new A000027(), k -> k.bitCount() > 1 && !k.isProbablePrime());
  }
}
