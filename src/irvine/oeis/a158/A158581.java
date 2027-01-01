package irvine.oeis.a158;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A158581 Numbers having in binary representation at least two ones and two zeros.
 * @author Gregory Morse
 */
public class A158581 extends FilterSequence {

  /** Construct the sequence. */
  public A158581() {
    super(1, new A000027(), n -> n.bitCount() >= 2 && n.bitLength() - n.bitCount() >= 2);
  }
}
