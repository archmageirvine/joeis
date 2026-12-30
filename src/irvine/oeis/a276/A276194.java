package irvine.oeis.a276;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A276194 Odd numbers whose binary representation contains an even number of 1's and at least one 0.
 * @author Gregory Morse
 */
public class A276194 extends FilterSequence {

  /** Construct the sequence. */
  public A276194() {
    super(1, new A000027(), t -> t.isOdd() && (t.bitCount() & 1) == 0 && t.bitCount() < t.bitLength());
  }
}
